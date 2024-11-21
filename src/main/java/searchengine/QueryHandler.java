package searchengine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QueryHandler {
    private List<List<String>> pages = new ArrayList<>();

    public QueryHandler(String filename) throws IOException {
        //createPages(filename);
        invertedIndex(filename);
    }

    /* private void createPages(String filename) throws IOException {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            var lastIndex = lines.size();
            for (var i = lines.size() - 1; i >= 0; --i) {
                if (lines.get(i).startsWith("*PAGE")) {
                    if (lastIndex - i > 2) {
                        pages.add(lines.subList(i, lastIndex));
                    }
                    lastIndex = i;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        Collections.reverse(pages);
    } */

    List<List<String>> search(String searchTerm) {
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
    }

    /* List<List<String>> search(String searchTerm) {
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

    public void invertedIndex(String filename) throws IOException{
        Map<String, List<String>> invertedIndex = new HashMap<>();

        List<String> lines = Files.readAllLines(Paths.get(filename));
        String currentPage = null;

        for (String line : lines) {

            if (line.startsWith("*PAGE")) {
                currentPage = line.substring(6).trim();
            } else if (currentPage != null) {

                invertedIndex.putIfAbsent(line, new ArrayList<String>());

                List<String> docList = invertedIndex.get(line);

                if (!docList.contains(currentPage)) {
                    docList.add(currentPage);
                }
            }

        }

    }

}
