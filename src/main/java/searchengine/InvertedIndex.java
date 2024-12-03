package searchengine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * Handles the logic behind the inverted index for more effecient searches
 * <p> Matches each unique word to the files that contain that specific word
 * 
 * @version?
 * @author? 
 */
public class InvertedIndex {



    private Map<String, List<String>> invertedIndex;
/**
 * Constructs a new instance of the inverted index by reading and processing the specified file
 * 
 * @param filename the name of the file
 * @throws IOException IO Exception if an I/O error occors while reading the file
 */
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

    /**
     * Retrieves the inverted index
     * @return a map with unique words as keys and values are the documents that contain the words
     */

    public Map<String, List<String>> getInvertedIndex() {
        return invertedIndex;
    }
}
