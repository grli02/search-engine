package searchengine;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.io.IOException;

public class Pages {

    private List<Page> pages;
    /**
     * 
     * @param filename
     * @throws IOException
     */

    public Pages(String filename) throws IOException {

        this.pages = new ArrayList<>();

        try {

            List<String> lines = Files.readAllLines(Paths.get(filename));

            var lastIndex = lines.size();
            for (var i = lines.size() - 1; i >= 0; --i) {
                if (lines.get(i).startsWith("*PAGE")) {
                    Page page = new Page(lines.subList(i, lastIndex));

                    pages.add(page);
                    lastIndex = i;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        Collections.reverse(pages);
    }

    public List<Page> getPages() {
        return pages;
    }

}