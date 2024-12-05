package searchengine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * Handles the logic behind the inverted index for more effecient searches
 * <p>
 * Matches each unique word to the files that contain that specific word
 * 
 * @version?
 * @author?
 */
public class InvertedIndex {

    private Map<String, Set<String>> invertedIndex;

    /**
     * Constructs a new instance of the inverted index by reading and processing the
     * specified file
     * 
     * @param 
     * 
     */
    public InvertedIndex (Pages pages) {
        this.invertedIndex = new HashMap<>();

        for (Page page : pages.getPages()) {

            List<String> pageContent = page.getPage().subList(2, page.getPage().size());

            for (String line : pageContent) {
                String[] words = line.toLowerCase().split("\\s");

                for (String word : words) {

                    if (!word.isEmpty()) {
                        invertedIndex.computeIfAbsent(word, k -> new HashSet<>()).add(page.getUrl()+"*"+page.getTitle());
                    }

                }
            }

        }

        // List<String> lines = Files.readAllLines(Paths.get(filename));
        // String currentPage = null;
        // String currentTitle = null;
        // int i = 0;

        // for (String line : lines) {

        // if (line.startsWith("*PAGE")) {
        // if (lines.get(i + 1).startsWith("*PAGE") || lines.get(i +
        // 2).startsWith("*PAGE")) {
        // currentPage = null;
        // currentTitle = null;

        // } else {
        // currentPage = line.substring(6).trim();
        // currentTitle = lines.get(i + 1);
        // }

        // } else if (currentPage != null) {

        // String[] words = line.toLowerCase().split("\\s");

        // for (String word : words) {
        // invertedIndex.putIfAbsent(word, new ArrayList<String>());

        // List<String> docList = invertedIndex.get(word);

        // if (!docList.contains(currentPage + "*" + currentTitle)) {
        // docList.add(currentPage + "*" + currentTitle);
        // }
        // }
        // }

        // i++;
        // }
    }

    /**
     * Retrieves the inverted index
     * 
     * @return a map with unique words as keys and values are the documents that
     *         contain the words
     */

    public Map<String, Set<String>> getInvertedIndex() {
        return invertedIndex;
    }
}

