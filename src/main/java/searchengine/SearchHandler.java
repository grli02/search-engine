package searchengine;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

//import com.sun.net.httpserver.HttpExchange;
//import com.sun.net.httpserver.HttpServer;

public class SearchHandler {
    // static final int BACKLOG = 0;
    // static final Charset CHARSET = StandardCharsets.UTF_8;

    private QueryHandler queryHandler;

    // private HttpServer server;
    public SearchHandler(QueryHandler queryHandler) {
        this.queryHandler = queryHandler;
    }

    public List<String> performSearch(String searchTerm) {
        String[] searchTermList = searchTerm.split("\\s");
        List<String> totalResults = new ArrayList<>();

        for (String term : searchTermList) {
            totalResults.addAll(queryHandler.listOfResults(term));
        }

        return totalResults;

    }

    public List<String> formatSearch(List<String> results) {

        List<String> formattedResults = new ArrayList<>();

        for (String page : results) {
            String[] result = page.split("\\*");
            formattedResults.add(String.format("{\"url\": \"%s\", \"title\": \"%s\"}",
                    result[0], result[1]));
        }
        return formattedResults;

    }

}
