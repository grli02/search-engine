package searchengine;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

public class Searcher {
    static final int BACKLOG = 0;
    static final Charset CHARSET = StandardCharsets.UTF_8;

    QueryHandler pages;
    HttpServer server;

    public void search(HttpExchange io) {
        String searchTerm = io.getRequestURI().getRawQuery().split("=")[1];

        List<String> response = new ArrayList<String>();
        for (String page : pages.listOfResults(searchTerm)) {
            String[] result = page.split("\\*");
            response.add(String.format("{\"url\": \"%s\", \"title\": \"%s\"}",
                    result[0], result[1]));
        }
        byte[] bytes = response.toString().getBytes(CHARSET);
        respond(io, 200, "application/json", bytes);
    }



}
