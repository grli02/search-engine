package searchengine;

import java.io.IOException;
import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles queries against the inverted index to retrieve relevant search results
 * 
 * @version?
 * @author?
 */
public class QueryHandler {
    private InvertedIndex invertedIndex;
    //private Pages pages;
    private List<String> formattedSearchTerm;
    private List<List<String>> formattedOrSearchTerm;
    
    /**
     * Constructs a new instance of QueryHandler
     * 
     * @param filename the name of the file
     * @throws IOException IO Exception if an I/O error occors while reading the file
     */
    public QueryHandler(InvertedIndex invertedIndex) {
        this.invertedIndex = invertedIndex;
        //this.pages = pages;

        /* SearchTermHandler searchTermHandler = new SearchTermHandler(searchTerm);
        formattedSearchTerm = searchTermHandler.getFormattedSearchTerm();
        formattedOrSearchTerm = searchTermHandler.getFormattedORSearchTerm(); */
    }

    /**Retrieves a list of results for the given search term
     * 
     * @param searchTerm the term to search for
     * @return a List of file references that match the search term
     */
    public List<String> listOfResults(String searchTerm) {
        SearchTermHandler searchTermHandler = new SearchTermHandler(searchTerm);
        formattedSearchTerm = searchTermHandler.getFormattedSearchTerm();
        formattedOrSearchTerm = searchTermHandler.getFormattedORSearchTerm();

        List<String> result = new ArrayList<>();

        if (formattedSearchTerm.size() != 0) {
            if (formattedSearchTerm.size() == 1 && invertedIndex.getInvertedIndex().containsKey(formattedSearchTerm.get(0))) {
                result = invertedIndex.getInvertedIndex().get(formattedSearchTerm.get(0));
            }
            else if(formattedSearchTerm.size() > 1){
                List<List<String>> results = spaceHandler(formattedSearchTerm);

                result = intersectionOfResults(results);
            }
        
        } else if(formattedOrSearchTerm.size() != 0){
            result = orHandler(formattedOrSearchTerm, result);
        }
        
        //
      /*   else if (formattedSearchTerm == null) {
            if (searchTerm.contains("OR")) {
                orHandler(searchTerm, result);

            } else {
                List<List<String>> results = spaceHandler(searchTerm);

                result = intersectionOfResults(results);
            }
        }

        if(result.size()>2){
            Ranker ranker = new Ranker(searchTerm, invertedIndex);

            result = ranker.rank(searchTerm, pages, result);
        }*/

        return result; 
    }

    
    /**
     * Splits a search term into individual words
     * @param searchTerm the term to search for
     * @return a List of individual query words
     */
    /* private List<String> splitQuery(String searchTerm) {
        List<String> queries = new ArrayList<>();

        searchTerm.toLowerCase().trim();

        if (!searchTerm.contains(" ")) {
            queries.add(searchTerm);
        } else if (searchTerm.contains(" ")) {
            queries = Arrays.asList(searchTerm.split(" "));
        }

        return queries;
    }  */

    /**
     * Finds the intersection of multiple result sets
     * @param results a List of List containing the file references 
     * @return a List of files that the input Lists have in common
     */

    private List<String> intersectionOfResults(List<List<String>> results) {
        List<String> intermediateResult = new ArrayList<>();

        if (!results.contains(null)) {
            intermediateResult = results.get(0);

            for (int i = 1; i < results.size(); i++) {
                intermediateResult = intermediateResult.stream()
                        .distinct()
                        .filter(results.get(i)::contains)
                        .collect(Collectors.toList());
            }
        }

        return intermediateResult;
    }

    /**
     * Handles multi word search terms by splitting them
     * @param searchTerm the term to search for
     * @return a List of a list that contains the results for a single term
     */
    private List<List<String>> spaceHandler(List<String> formattedSearchTerm) {
        List<List<String>> results = new ArrayList<>();

        for (String query : formattedSearchTerm) {
            query = query.toLowerCase();
            results.add(invertedIndex.getInvertedIndex().get(query));
        }

        return results;
    }

    /**
     * Processes queries separated by "OR"
     * @param searchTerm the term to search for
     * @return a combined List  of results for all components of the query
     */

    private List<String> orHandler(List<List<String>> formattedOrSearchTerm, List<String> result) {
        //List<String> orResults = new ArrayList<>();

        //orResults = Arrays.asList(searchTerm.split(" OR "));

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
