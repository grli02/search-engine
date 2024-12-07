package searchengine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Handles formatting and processing of search terms
 * <p>
 * Supports simple and OR-based search queries
 * 
 * @author Group 29
 */
public class SearchTermHandler {

    List<String> formattedSearchTerm;
    List<List<String>> formattedORSearchTerm;

    /**
     * Constructs a SearchTermHandler and formats the searchterm
     * 
     * @param searchTerm Search query to process
     */
    public SearchTermHandler(String searchTerm) {

        formattedSearchTerm = new ArrayList<>();
        formattedORSearchTerm = new ArrayList<>();

        format(searchTerm);
        formatOR(searchTerm);
    }

    /**
     * Formats a non-OR search term
     * 
     * @param searchTerm Search term to format
     */
    private void format(String searchTerm) {
        if (!searchTerm.contains("OR")) {
            formattedSearchTerm = splitQuery(searchTerm.toLowerCase());
        }
    }

    /**
     * Formats an OR-bases search term.
     * 
     * @param searchTerm Search term to format
     */
    private void formatOR(String searchTerm) {
        if (searchTerm.contains("OR")) {
            List<String> orSearchTerms = new ArrayList<>();

            orSearchTerms = Arrays.asList(searchTerm.split(" OR "));

            for (String term : orSearchTerms) {
                formattedORSearchTerm.add(splitQuery(term.toLowerCase()));
            }
        }
    }

    /**
     * Splits a search term into individual terms
     * 
     * @param searchTerm Search term to format
     * @return List of individual search terms
     */
    private List<String> splitQuery(String searchTerm) {
        List<String> queries = new ArrayList<>();

        searchTerm.toLowerCase().trim();

        if (!searchTerm.contains(" ")) {
            queries.add(searchTerm);
        } else if (searchTerm.contains(" ")) {
            queries = Arrays.asList(searchTerm.split(" "));
        }

        return queries;
    }

    /**
     * Getter that returns formatted search terms for non-OR based queries.
     * 
     * @return List of formatted search terms
     */

    public List<String> getFormattedSearchTerm() {
        return formattedSearchTerm;
    }

    /**
     * Getter that returns formatted search terms for OR-based queries.
     * 
     * @return List of lists containing formatted OR search terms
     */
    public List<List<String>> getFormattedORSearchTerm() {
        return formattedORSearchTerm;
    }
}
