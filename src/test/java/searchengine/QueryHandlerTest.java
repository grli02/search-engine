package searchengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QueryHandlerTest {
    private QueryHandler queryHandler;

    @BeforeEach
    void setUp() throws IOException {

        String testFileName = "data/test-file.txt";

        Pages pages = new Pages(testFileName);
        queryHandler = new QueryHandler(new InvertedIndex(pages));
    }

    @Test
    void testResultList() {
        SearchTermHandler searchTermHandler = new SearchTermHandler("word1");
        List<String> formattedSearchTerm = searchTermHandler.getFormattedSearchTerm();
        List<List<String>> formattedOrSearchTerm = searchTermHandler.getFormattedORSearchTerm();
        List<String> results = queryHandler.listOfResults("word1");

        assertNotNull(results, "Results should not be null");
    }

    @Test
    void testSingleWordQuery() throws IOException {
        List<String> results = queryHandler.listOfResults("word1");

        assertNotNull(results, "Results should not be null");
        assertEquals(2, results.size(), "There should be 2 results for 'word1'");
        assertTrue(results.contains("http://page1.com*title1"), "Results should contain 'http://page1.com*title1'");
        assertTrue(results.contains("http://page2.com*title2"), "Results should contain 'http://page2.com*title2'");
    }

    @Test
    void testMultiWordQuery() {
        List<String> results = queryHandler.listOfResults("word1 word2");

        assertNotNull(results, "Results should not be null");
        assertEquals(1, results.size(), "There should be 1 result for 'word1 word2'");
        assertTrue(results.contains("http://page1.com*title1"), "Results should contain 'http://page1.com*title1'");
    }

    @Test
    void testMultiWordQueryWithOr() {
        List<String> results = queryHandler.listOfResults("word1 OR word3");

        assertNotNull(results, "Results should not be null");
        assertEquals(2, results.size(), "There should be 2 results for 'word1 OR word3'");
        assertTrue(results.contains("http://page1.com*title1"), "Results should contain 'http://page1.com*title1'");
        assertTrue(results.contains("http://page2.com*title2"), "Results should contain 'http://page2.com*title2'");
    }

    @Test
    void testNoMatchQuery() {
        List<String> results = queryHandler.listOfResults("nonexistent");

        assertNotNull(results, "Results should not be null");
        assertTrue(results.isEmpty(), "Results should be empty for 'nonexistent'");
    }

    @Test
    void testEmptyQuery() {
        List<String> results = queryHandler.listOfResults("");

        assertNotNull(results, "Results should not be null");
        assertTrue(results.isEmpty(), "Results should be empty for an empty query");
    }
}
