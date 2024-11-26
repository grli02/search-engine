package searchengine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InvertedIndex {

    private Map<String, List<String>> invertedIndex;

    public InvertedIndex(String filename) throws IOException {
        this.invertedIndex = new HashMap<>();

        List<String> lines = Files.readAllLines(Paths.get(filename));
        String currentPage = null;
        String currentTitle = null;
        int i = 0;

        for (String line : lines) {

            if (line.startsWith("*PAGE")) {
                if (lines.get(i + 1).startsWith("*PAGE") || lines.get(i + 2).startsWith("*PAGE")) {
                    currentPage = null;
                    currentTitle = null;

                } else {
                    currentPage = line.substring(6).trim();
                    currentTitle = lines.get(i + 1);
                }

            } else if (currentPage != null) {

                String[] words = line.toLowerCase().split("\\s");

                for (String word : words) {
                    invertedIndex.putIfAbsent(word, new ArrayList<String>());

                    List<String> docList = invertedIndex.get(word);

                    if (!docList.contains(currentPage + "*" + currentTitle)) {
                        docList.add(currentPage + "*" + currentTitle);
                    }
                }
            }

            i++;
        }
    }

    public Map<String, List<String>> getInvertedIndex() {
        return invertedIndex;
    }
}
