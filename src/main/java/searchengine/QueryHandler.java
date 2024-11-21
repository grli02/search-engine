package searchengine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QueryHandler {
 private List<List<String>> pages = new ArrayList<>();

    public QueryHandler(String filename) throws IOException {
        createPages(filename);
    }

    private void createPages(String filename) throws IOException {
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
    }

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

}