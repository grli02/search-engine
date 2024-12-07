package searchengine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Handles an inverted index for efficient searches.
 * <p>
 * Maps unique words to the pages containing them.
 * 
 * @author Group 29
 */

public class InvertedIndex {

    private Map<String, Set<String>> invertedIndex;

    /**
     * Constructs an inverted index from a collection of pages.
     * <p>
     * Maps each line to a set of page URLs and titles.
     * 
     * @param pages A collection of pages to index
     */
    public InvertedIndex(Pages pages) {
        this.invertedIndex = new HashMap<>();

        for (Page page : pages.getPages()) {

            List<String> pageContent = page.getPage().subList(2, page.getPage().size());

            for (String line : pageContent) {

                invertedIndex.putIfAbsent(line, new HashSet<String>());

                Set<String> docSet = invertedIndex.get(line);

                docSet.add(page.getUrl() + "*" + page.getTitle());
            }

        }

    }

    /**
     * Retrieves the inverted index
     * 
     * @return a map with unique words as keys and values are the documents that
     *         contain the words.
     */

    public Map<String, Set<String>> getInvertedIndex() {
        return invertedIndex;
    }
}
