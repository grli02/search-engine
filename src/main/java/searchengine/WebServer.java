package searchengine;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

/**
 * Handles a web web server for handling search requests and serving web
 * resources
 * 
 * @author Group 29
 */

public class WebServer {
  static final int BACKLOG = 0;
  static final Charset CHARSET = StandardCharsets.UTF_8;

  private QueryHandler queryHandler;
  HttpServer server;
  private Pages pages;

  /**
   * Constructs a web server and initializes HTTP server contexts.
   * 
   * @param port     Port number for incoming HTTP requests
   * @param filename File used to initialize the queryHandler
   * @throws IOException if server creation or context setup fails
   */
  public WebServer(int port, String filename) throws IOException {
    this.pages = new Pages(filename);
    this.queryHandler = new QueryHandler(new InvertedIndex(pages), pages);
    server = HttpServer.create(new InetSocketAddress(port), BACKLOG);

    server.createContext("/", io -> respond(io, 200, "text/html", getFile("web/index.html")));
    server.createContext("/search", this::serverSearch);
    server.createContext(
        "/favicon.ico", io -> respond(io, 200, "image/x-icon", getFile("web/favicon.ico")));
    server.createContext(
        "/code.js", io -> respond(io, 200, "application/javascript", getFile("web/code.js")));
    server.createContext(
        "/style.css", io -> respond(io, 200, "text/css", getFile("web/style.css")));
    server.start();

    String msg = " WebServer running on http://localhost:" + port + " ";
    System.out.println("╭" + "─".repeat(msg.length()) + "╮");
    System.out.println("│" + msg + "│");
    System.out.println("╰" + "─".repeat(msg.length()) + "╯");
  }

  /**
   * Processes search requests and returns formatted results
   * Handles the search requests sent to the server and responds with the
   * formatted search results.
   * 
   * @param io HTTP exchange representing the search request
   * @throws IOException If search processing fails
   */
  private void serverSearch(HttpExchange io) throws IOException {
    String searchTerm = io.getRequestURI().getQuery().split("=")[1];

    List<String> result = queryHandler.listOfResults(searchTerm);
    List<String> formattedResults = queryHandler.formatSearch(result);

    byte[] bytes = formattedResults.toString().getBytes(CHARSET);
    respond(io, 200, "application/json", bytes);
  }

  /**
   * Reads the contents of a file and returns it as a byte array
   * 
   * @param filename the name of the file to be read
   * @return byte array
   */
  private byte[] getFile(String filename) {
    try {
      return Files.readAllBytes(Paths.get(filename));
    } catch (IOException e) {
      e.printStackTrace();
      return new byte[0];
    }
  }

  /**
   * Sends a response in a HTTP format with a status code, MIME type and response
   * body.
   * 
   * @param io       HTTP exchange representing the search request
   * @param code     the HTTP status code to include in the response.
   * @param mime     the MIME type of the response content
   * @param response the response body as a byte array
   */

  private void respond(HttpExchange io, int code, String mime, byte[] response) {
    try {
      io.getResponseHeaders()
          .set("Content-Type", String.format("%s; charset=%s", mime, CHARSET.name()));
      io.sendResponseHeaders(200, response.length);
      io.getResponseBody().write(response);
    } catch (Exception e) {
    } finally {
      io.close();
    }
  }

}