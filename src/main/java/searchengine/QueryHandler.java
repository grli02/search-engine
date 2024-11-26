package searchengine;

//import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
//import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QueryHandler {
    // private List<List<String>> pages = new ArrayList<>();
    private Map<String, List<String>> invertedIndex;

    public QueryHandler(String filename) throws IOException {
        InvertedIndex invertedIndex = new InvertedIndex(filename);
        this.invertedIndex = invertedIndex.getInvertedIndex();
    }

    public List<String> listOfResults(String searchTerm) {
        List<String> result = new ArrayList<>();


        if (invertedIndex.containsKey(searchTerm)) {
            result = invertedIndex.get(searchTerm);
        }
        return result;
    }
}
