package searchengine;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class RankerTest {

    private Ranker ranker;
    private QueryHandler queryHandler;
    private Pages pages;

    @BeforeEach
    public void setUp() throws IOException {
        String testFileName = "data/test-file.txt";
        pages = new Pages(testFileName);
        ranker = new Ranker(new InvertedIndex(pages));
        queryHandler = new QueryHandler(new InvertedIndex(pages), pages);

    }

    @Test
    public void testEmptyQuery() {
        List<String> listOfResults = queryHandler.listOfResults("nonexistent");
        List<String> rankedList = ranker.rank("nonexistent", pages, listOfResults);

        assertTrue(rankedList.isEmpty());
    }

    @Test
    public void testTFIDFRanking() {
        String searchTerm = "word1 OR word3";
        List<String> listOfResults = queryHandler.listOfResults(searchTerm);
        List<String> rankedList = ranker.rank(searchTerm, pages, listOfResults);
        List<String> expectedList = new ArrayList<>() {
            {
                add("http://page2.com*title2");
                add("http://page1.com*title1");
            }
        };

        assertEquals(expectedList, rankedList);
    }
}
