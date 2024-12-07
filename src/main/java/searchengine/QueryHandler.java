package searchengine;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages search queries against an inverted index.
 * <p>
 * Handles searching, result ranking, and result formatting.
 * 
 * @author Group 29
 */
public class QueryHandler {
    private InvertedIndex invertedIndex;
    private Pages pages;

   

     /**
      * Constructs a QueryHandler with an inverted index and pages.
      *
      * @param invertedIndex Index of search terms
      * @param pages Collection of pages
      */
    public QueryHandler(InvertedIndex invertedIndex, Pages pages) {
        this.invertedIndex = invertedIndex;
        this.pages = pages;

    }

    /**
     * Retrieves a list of results for a given search term
     * 
     * @param searchTerm the term to search for
     * @return a List of matching page references
     */
    public List<String> listOfResults(String searchTerm) {
        SearchTermHandler searchTermHandler = new SearchTermHandler(searchTerm);
        List<String> formattedSearchTerm = searchTermHandler.getFormattedSearchTerm();
        List<List<String>> formattedOrSearchTerm = searchTermHandler.getFormattedORSearchTerm();

        List<String> result = new ArrayList<>();

        if (formattedSearchTerm.size() != 0) {
            if (formattedSearchTerm.size() == 1
                    && invertedIndex.getInvertedIndex().containsKey(formattedSearchTerm.get(0))) {
                result.addAll(invertedIndex.getInvertedIndex().get(formattedSearchTerm.get(0)));
            } else if (formattedSearchTerm.size() > 1) {
                List<List<String>> results = spaceHandler(formattedSearchTerm);

                result = intersectionOfResults(results);
            }

        } else if (formattedOrSearchTerm.size() != 0) {
            result = orHandler(formattedOrSearchTerm, result);
        }

        Ranker ranker = new Ranker(invertedIndex);
        result = ranker.rank(searchTerm, pages, result);

        return result;
    }

    /**
     * Formats the search results into a JSON-compatible structure
     * 
     * @param results a Unformatted search results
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

    /**
     * Finds common results across multiple search terms
     * 
     * @param results a List of List containing the file references
     * @return a List of files that the input Lists have in common
     */

    private List<String> intersectionOfResults(List<List<String>> results) {
        List<String> intermediateResult = new ArrayList<>();

        for (List<String> result : results) {
            if (!result.isEmpty()) {
                intermediateResult = results.get(0);

                for (int i = 1; i < results.size(); i++) {
                    intermediateResult = intermediateResult.stream()
                            .distinct()
                            .filter(results.get(i)::contains)
                            .collect(Collectors.toList());
                }
            }
        }

        return intermediateResult;
    }


     /**
      * Processes multi-word search terms.

      * @param formattedSearchTerm Processed ssearch terms
      * @return Results for each search term
      */
    private List<List<String>> spaceHandler(List<String> formattedSearchTerm) {
        List<List<String>> results = new ArrayList<>();

        for (String query : formattedSearchTerm) {
            query = query.toLowerCase();
            List<String> intermediate = new ArrayList<>();
            if (invertedIndex.getInvertedIndex().containsKey(query)) {
                intermediate.addAll(invertedIndex.getInvertedIndex().get(query));
            }
            results.add(intermediate);
        }

        return results;
    }

  

     /**
      * Handles search terms connected by "OR".
      *
      * @param formattedOrSearchTerm OR-seperated search terms
      * @param result Initial results list
      * @return Combined search results
      */
    private List<String> orHandler(List<List<String>> formattedOrSearchTerm, List<String> result) {
        // List<String> orResults = new ArrayList<>();

        // orResults = Arrays.asList(searchTerm.split(" OR "));

        List<List<String>> intermediateResults = new ArrayList<>();

        for (List<String> formattedSearchTerm : formattedOrSearchTerm) {
            List<List<String>> results = spaceHandler(formattedSearchTerm);

            intermediateResults.add(intersectionOfResults(results));
        }

        for (List<String> intermediateList : intermediateResults) {
            for (String intermediate : intermediateList) {
                if (!result.contains(intermediate)) {
                    result.add(intermediate);
                }
            }
        }

        return result;
    }

}
