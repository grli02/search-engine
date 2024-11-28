package searchengine;

//import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.HashSet;
import java.util.List;
//import java.util.Collections;
//import java.util.List;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

public class WebServer {
  static final int BACKLOG = 0;
  static final Charset CHARSET = StandardCharsets.UTF_8;

  private QueryHandler queryHandler;
  HttpServer server;
  private SearchHandler searchHandler;

  public WebServer(int port, String filename) throws IOException {
    this.queryHandler = new QueryHandler(filename);
    this.searchHandler = new SearchHandler(queryHandler);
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

  public void serverSearch(HttpExchange io) {
    String searchTerm = io.getRequestURI().getQuery().split("=")[1];

    List<String> result = queryHandler.listOfResults(searchTerm);
    //List<String> result = searchHandler.performSearch(searchTerm);
    List<String> formattedResults = searchHandler.formatSearch(result);

    byte[] bytes = formattedResults.toString().getBytes(CHARSET);
    respond(io, 200, "application/json", bytes);
  }

  /*
   * public void formatSearchTerm(String searchTerm) {
   * String[] searchTermList = searchTerm.split("\\s");
   * 
   * List<List<String>> totalResults = new ArrayList<>();
   * for (String subQuery : searchTermList) {
   * totalResults.add(pages.listOfResults(subQuery));
   * }
   * HashSet<String> intersection = new HashSet<>();
   * for (List<String> result : totalResults) {
   * intersection = intersection(result, result);
   * }
   * }
   */

  public byte[] getFile(String filename) {
    try {
      return Files.readAllBytes(Paths.get(filename));
    } catch (IOException e) {
      e.printStackTrace();
      return new byte[0];
    }
  }

  public void respond(HttpExchange io, int code, String mime, byte[] response) {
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