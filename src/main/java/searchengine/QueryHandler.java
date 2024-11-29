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

public class QueryHandler {
    private Map<String, List<String>> invertedIndex;
    private List<String> result;

    public QueryHandler(String filename) throws IOException {
        InvertedIndex invertedIndex = new InvertedIndex(filename);
        this.invertedIndex = invertedIndex.getInvertedIndex();
    }

    public List<String> listOfResults(String searchTerm) {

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

        return result;
    }

    public List<String> splitQuery(String searchTerm) {
        List<String> queries = new ArrayList<>();

        searchTerm.toLowerCase().trim();

        if (!searchTerm.contains(" ")) {
            queries.add(searchTerm);
        } else if (searchTerm.contains(" ")) {
            queries = Arrays.asList(searchTerm.split(" "));
        }

        return queries;
    }

    public List<String> intersectionOfResults(List<List<String>> results) {
        List<String> intermediateResult = new ArrayList<>();

        if(!results.contains(null)){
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

    public List<List<String>> spaceHandler(String searchTerm) {
        List<List<String>> results = new ArrayList<>();

        for (String query : splitQuery(searchTerm)) {
            query = query.toLowerCase();
            results.add(invertedIndex.get(query));
        }

        return results;
    }

    public List<String> orHandler(String searchTerm) {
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
