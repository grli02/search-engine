package searchengine;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.io.IOException;

/**
 * Handles a collection of web pages loaded from a file 
 * 
 * @author Group 29
 */
public class Pages {

    private List<Page> pages;
    /**
     * Constructs Pages by reading and parsing a file of page data 
     * <p> 
     * Extracts individual pages and stores them in order.
     * 
     * @param filename Path to the file containing the file
     * @throws IOException If there is an error reading the file
     */
    public Pages(String filename) throws IOException {

        this.pages = new ArrayList<>();

        try {

            List<String> lines = Files.readAllLines(Paths.get(filename));

            var lastIndex = lines.size();
            for (var i = lines.size() - 1; i >= 0; --i) {
                if (lines.get(i).startsWith("*PAGE")) {
                    if(lastIndex - i > 2){

                        pages.add(new Page(lines.subList(i, lastIndex)));
                        
                    }
                    lastIndex = i;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        Collections.reverse(pages);
    }


    /**
     * Getter that returns the list of parsed pages.
     * @return List of Page objects
     */
    public List<Page> getPages() {
        return pages;
    }

}