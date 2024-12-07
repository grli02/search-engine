package searchengine;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.Test;

public class PagesTest {
    private Pages pages;

    @Test
    public void pagesSetUpTest() throws IOException {
        pages = new Pages("data/test-file-errors.txt");

        assertEquals(pages.getPages().size(), 2);
    }

    @Test
    public void invalidFilenameTest() throws IOException {
        boolean thrown = false;

        try {
            pages = new Pages("nonexistentFile");
        } catch (IOException e) {
            thrown = true;
        }

        assertTrue(thrown);
    }
}
