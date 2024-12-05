package searchengine;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

class QueryHandlerTest {
    private InvertedIndex invertedIndex;


    @Test
    void testSingleWordQuery() throws IOException {
        String testFileName = Files.readString(Paths.get("config.txt")).strip();
        InvertedIndex invertedIndex = new InvertedIndex(testFileName);

        QueryHandler queryHandler = new QueryHandler(invertedIndex);

        List<String> results = queryHandler.listOfResults("word1");

        assertNotNull(results, "Results should not be null");
        assertEquals(2, results.size(), "There should be 2 results for 'word1'");
        assertTrue(results.contains("page1"), "Results should contain 'page1'");
        assertTrue(results.contains("page2"), "Results should contain 'page2'");
    }

    @Test
    void testMultiTermQuery() throws IOException {
        String testFileName = Files.readString(Paths.get("config.txt")).strip();
        InvertedIndex invertedIndex = new InvertedIndex(testFileName);

        QueryHandler queryHandler = new QueryHandler(invertedIndex);

        List<String> results = queryHandler.listOfResults("word1 word2");

        assertNotNull(results, "Results should not be null");
        assertEquals(2, results.size(), "There should be 1 results for 'word1 word2'");
        assertTrue(results.contains("page1"), "Results should contain 'page1'");
        assertTrue(results.contains("page2"), "Results should contain 'page2'");
    }

    @Test
    void testMultiTermQueryWithOr() throws IOException {
        String testFileName = Files.readString(Paths.get("config.txt")).strip();
        InvertedIndex invertedIndex = new InvertedIndex(testFileName);

        QueryHandler queryHandler = new QueryHandler(invertedIndex);

        List<String> results = queryHandler.listOfResults("word1 OR word3");

        assertNotNull(results, "Results should not be null");
        assertEquals(2, results.size(), "There should be 2 results for 'word1 OR word3'");
        assertTrue(results.contains("page1"), "Results should contain 'page1'");
        assertTrue(results.contains("page2"), "Results should contain 'page2'");
    }

    @Test
    void testQueryRanking() throws IOException {

        String testFileName = Files.readString(Paths.get("config.txt")).strip();
        InvertedIndex invertedIndex = new InvertedIndex(testFileName);

        QueryHandler queryHandler = new QueryHandler(invertedIndex);

        List<String> firstQuery = queryHandler.listOfResults("word1 OR word2");
        List<String> secondaryQuery = queryHandler.listOfResults("word1 word3 OR word1");

        assertEquals(firstQuery, secondaryQuery, "Queries should return equivalent results");
    }

}
