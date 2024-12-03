package searchengine;

//import java.nio.charset.Charset;
//import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

//import com.sun.net.httpserver.HttpExchange;
//import com.sun.net.httpserver.HttpServer;

/**
 * Handles the logic behind making a search
 * @version?
 * @author? 
 * 
 */
public class SearchHandler {
    // static final int BACKLOG = 0;
    // static final Charset CHARSET = StandardCharsets.UTF_8;

    private QueryHandler queryHandler;

    // private HttpServer server;

    /**
     * Constructs a new instance of SearchHandler 
     * @param queryHandler the queryHandler from the QueryHandler class
     */
    public SearchHandler(QueryHandler queryHandler) {
        this.queryHandler = queryHandler;
    }

    /**
     * Performs a search for a given term by splitting it into individual words
     *  and using the QueryHandler to combine the results into a list
     * 
     * @param searchTerm the search term to process and search for
     * @return a list of the results for each word in the search
     */
/*     public List<String> performSearch(String searchTerm) {
        String[] searchTermList = searchTerm.split("\\s");
        List<String> totalResults = new ArrayList<>();

        for (String term : searchTermList) {
            totalResults.addAll(queryHandler.listOfResults(term));
        }

        return totalResults;

    } */

    /**
     * Formats the search results into a JSON-compatible structure
     * @param results a non-formated list of searchresults
     * @return a list of formatted search results
     */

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
