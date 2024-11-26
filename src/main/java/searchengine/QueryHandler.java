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
        // createPages(filename);
        this.invertedIndex = new HashMap<>();
        invertedIndex(filename);
    }

    private void invertedIndex(String filename) throws IOException {

        List<String> lines = Files.readAllLines(Paths.get(filename));
        String currentPage = null;
        String currentTitle = null;
        int i = 0;

        for (String line : lines) {

            if (line.startsWith("*PAGE")) {
                if(lines.get(i+1).startsWith("*PAGE") || lines.get(i+2).startsWith("*PAGE")){
                    currentPage = null;
                    currentTitle = null;

                }else{
                    currentPage = line.substring(6).trim();
                    currentTitle = lines.get(i + 1);
                }
                
            } else if (currentPage != null) {

                String[] words = line.toLowerCase().split("\\s");

                for (String word : words) {
                    invertedIndex.putIfAbsent(word, new ArrayList<String>());

                    
                    List<String> docList = invertedIndex.get(word);

                    if (!docList.contains(currentPage+"*"+currentTitle)) {
                        docList.add(currentPage + "*" + currentTitle);
                    }
                }  
            }

            i++;
        }
    }

    public List<String> listOfResults(String searchTerm) {
        List<String> result = new ArrayList<>();

        if (invertedIndex.containsKey(searchTerm)) {
            result = invertedIndex.get(searchTerm);
        }

        if (result == null) {
            System.out.println("No web page contains the query word.");
        }

        return result;
    }

    /*
     * private void createPages(String filename) throws IOException {
     * try {
     * List<String> lines = Files.readAllLines(Paths.get(filename));
     * var lastIndex = lines.size();
     * for (var i = lines.size() - 1; i >= 0; --i) {
     * if (lines.get(i).startsWith("*PAGE")) {
     * if (lastIndex - i > 2) {
     * pages.add(lines.subList(i, lastIndex));
     * }
     * lastIndex = i;
     * }
     * }
     * } catch (FileNotFoundException e) {
     * e.printStackTrace();
     * }
     * Collections.reverse(pages);
     * }
     */

    /*  List<List<String>> search(String searchTerm) {
        var result = new ArrayList<List<String>>();
        for (var page : pages) {
            if (page.contains(searchTerm)) {
                result.add(page);
            }
        }
        if (result.size() == 0) {
            System.out.println("No web page contains the query word.");
        }
        return result;
    } */

}
