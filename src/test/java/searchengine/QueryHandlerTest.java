package searchengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QueryHandlerTest {
    private QueryHandler queryHandler;

    @BeforeEach
    void setUp() throws IOException {

        String testFileName = "data/test-file.txt";

        Pages pages = new Pages(testFileName);
        queryHandler = new QueryHandler(new InvertedIndex(pages), pages);
    }

    @Test
    void testResultList() {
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

        assertTrue(results.isEmpty(), "Results should be empty for 'nonexistent'");
    }

    @Test
    void testNoMatchMultiWordQuery() {
        List<String> results = queryHandler.listOfResults("word1 nonexistent");

        assertTrue(results.isEmpty(), "Results should be empty for 'word nonexistent'");
        List<String> expectedComponents = Arrays.asList("word1", "nonexistent");
        SearchTermHandler searchTermHandler = new SearchTermHandler("word1 nonexistent");
        List<String> actualComponents = searchTermHandler.getFormattedSearchTerm();

        assertEquals(expectedComponents, actualComponents, "Search term components should match the expected split");
  
    }



    @Test
    void testEmptyQuery() {
        List<String> results = queryHandler.listOfResults("");

        assertTrue(results.isEmpty(), "Results should be empty for an empty query");
    }
}
