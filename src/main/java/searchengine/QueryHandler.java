package searchengine;

//import java.io.FileNotFoundException;
import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
//import java.util.Collections;
//import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Handles queries against the inverted index to retrieve relevant search results
 * 
 * @version?
 * @author?
 */
public class QueryHandler {
    private Map<String, List<String>> invertedIndex;
    private List<Page> pages;
    private List<String> result;

    /**
     * Constructs a new instance of QueryHandler
     * 
     * @param filename the name of the file
     * @throws IOException IO Exception if an I/O error occors while reading the file
     */
    public QueryHandler(String filename) throws IOException {
        InvertedIndex invertedIndex = new InvertedIndex(filename);
        this.invertedIndex = invertedIndex.getInvertedIndex();

        Pages pages = new Pages(filename);
        this.pages = pages.getPages();
    }

    /**Retrieves a list of results for the given search term
     * 
     * @param searchTerm the term to search for
     * @return a List of file references that match the search term
     */
    public List<String> listOfResults(String searchTerm) throws IOException {

        result = new ArrayList<>();

        if (splitQuery(searchTerm).size() == 1) {
            searchTerm = searchTerm.toLowerCase();
            if (invertedIndex.containsKey(searchTerm)) {
                result = invertedIndex.get(searchTerm);
            }
        } else if (splitQuery(searchTerm).size() > 1) {
            if (searchTerm.contains("OR")) {
                orHandler(searchTerm);

            } else {
                List<List<String>> results = spaceHandler(searchTerm);

                result = intersectionOfResults(results);
            }
        }

        if(result.size()>2){
            Ranker ranker = new Ranker(result, searchTerm, invertedIndex);

            result = ranker.rank(searchTerm, pages);
        }

        return result;
    }

    /**
     * Splits a search term into individual words
     * @param searchTerm the term to search for
     * @return a List of individual query words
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
    private List<List<String>> spaceHandler(String searchTerm) {
        List<List<String>> results = new ArrayList<>();

        for (String query : splitQuery(searchTerm)) {
            query = query.toLowerCase();
            results.add(invertedIndex.get(query));
        }

        return results;
    }

    /**
     * Processes queries separated by "OR"
     * @param searchTerm the term to search for
     * @return a combined List  of results for all components of the query
     */

    private List<String> orHandler(String searchTerm) {
        List<String> orResults = new ArrayList<>();

        orResults = Arrays.asList(searchTerm.split(" OR "));

        List<List<String>> intermediateResults = new ArrayList<>();

        for (String orResult : orResults) {
            List<List<String>> results = spaceHandler(orResult);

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
