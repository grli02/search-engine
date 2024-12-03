package searchengine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.*;

class QueryHandlerTest {

    private QueryHandler queryHandler;

    // Mock implementation of InvertedIndex for testing
    private class MockInvertedIndex {
        public Map<String, List<String>> getInvertedIndex() {
            Map<String, List<String>> mockIndex = new HashMap<>();
            mockIndex.put("apple", Arrays.asList("doc1", "doc2"));
            mockIndex.put("banana", Arrays.asList("doc2", "doc3"));
            mockIndex.put("cherry", Arrays.asList("doc1", "doc3", "doc4"));
            return mockIndex;
        }
    }

    @BeforeEach
    void setUp() throws IOException {
        // Mock the QueryHandler to use the test inverted index
        queryHandler = new QueryHandler("mockFile") {
            @Override
            public Map<String, List<String>> getInvertedIndex() {
                return new MockInvertedIndex().getInvertedIndex();
            }
        };
    }

    @Test
    void testSingleTermQuery() {
        List<String> results = queryHandler.listOfResults("apple");
        assertEquals(Arrays.asList("doc1", "doc2"), results, "Single-term query succeeded");
    }

    @Test
    void testMultiTermQueryWithOR() {
        List<String> results = queryHandler.listOfResults("apple OR banana");
        List<String> expected = Arrays.asList("doc1", "doc2", "doc3");
        assertTrue(results.containsAll(expected) && expected.containsAll(results), "Multi-term OR query succeeded");
    }

    @Test
    void testSplitQuery() {
        List<String> queries = queryHandler.splitQuery("apple banana");
        assertEquals(Arrays.asList("apple", "banana"), queries, "Split query failed");
    }

    @Test
    void testIntersectionOfResults() {
        List<List<String>> input = Arrays.asList(
            Arrays.asList("doc1", "doc2", "doc3"),
            Arrays.asList("doc2", "doc3"),
            Arrays.asList("doc3", "doc4")
        );
        List<String> results = queryHandler.intersectionOfResults(input);
        assertEquals(Collections.singletonList("doc3"), results, "Intersection of results failed");
    }
}

