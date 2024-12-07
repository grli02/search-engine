package searchengine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/**
 * Ranks search results using TF-IDF scoring.
 * 
 * @author Group 29
 */
public class Ranker {
    private List<String> rankedResults;
    private InvertedIndex invertedIndex;

    /**
     * Constructs a Ranker with given inverted index
     * 
     * @param invertedIndex the inverted index to use for ranking
     */
    public Ranker(InvertedIndex invertedIndex) {
        rankedResults = new ArrayList<>();

        this.invertedIndex = invertedIndex;
    }

    /**
     * Ranks search results based on relevance to the search term
     * 
     * @param searchTerm    Term to search for
     * @param pages         Collection of pages
     * @param listOfResults Results to rank
     * @return Ranked list of results
     */
    public List<String> rank(String searchTerm, Pages pages, List<String> listOfResults) {

        Map<String, Double> rankedMap = createRankedMap(searchTerm, pages, listOfResults);

        rankedResults = rankedMap.entrySet().stream()
                .sorted(Entry.<String, Double>comparingByValue()
                        .reversed())
                .map(Entry::getKey)
                .toList();

        return rankedResults;
    }

    /**
     * Creates a ranked map of results with their relevance scores
     * 
     * @param searchTerm    Term to search for
     * @param pages         Collection of pages
     * @param listOfResults Results to rank
     * @return Map of results with their scores
     */
    private Map<String, Double> createRankedMap(String searchTerm, Pages pages, List<String> listOfResults) {
        SearchTermHandler searchTermHandler = new SearchTermHandler(searchTerm);
        Map<String, Double> rankedMap = new HashMap<>();

        if (!searchTerm.contains("OR")) {
            List<String> formattedSearchTerms = searchTermHandler.getFormattedSearchTerm();

            for (String result : listOfResults) {

                Double score = calculateScore(pages, formattedSearchTerms, result);

                rankedMap.put(result, score);
            }
        } else {
            List<List<String>> formattedOrSearchTerms = searchTermHandler.getFormattedORSearchTerm();

            for (List<String> andTerms : formattedOrSearchTerms) {
                for (String result : listOfResults) {

                    Double score = calculateScore(pages, andTerms, result);

                    rankedMap.putIfAbsent(result, score);

                    if (score > rankedMap.get(result)) {
                        rankedMap.put(result, score);
                    }
                }
            }
        }
        return rankedMap;
    }

    /**
     * Calculates the relevance score for a specific result
     * 
     * @param pages      Collection of pages
     * @param searchTerm Term to search for
     * @param result     Specific result to score
     * @return Calculated relevance score
     */
    private Double calculateScore(Pages pages, List<String> searchTerms, String result) {
        Double scoreSum = 0.0;

        for (String term : searchTerms) {
            Double idf = calculateIDF(pages.getPages().size(), invertedIndex.getInvertedIndex().get(term).size());

            for (Page page : pages.getPages()) {
                if (result.equals(page.getPageID())) {
                    Double tf = calculateTF(termCounter(term, page), page.getWordCount());

                    scoreSum += tf * idf;
                }
            }
        }

        return scoreSum;
    }

    /**
     * Counts occurences of a term in a page
     * 
     * @param term Term to count
     * @param page Page to search
     * @return Number of term occurences
     */
    private int termCounter(String term, Page page) {
        int termCountPerPage = 0;
        for (String word : page.getPage()) {
            if (term.equals(word)) {
                termCountPerPage++;
            }
        }
        return termCountPerPage;
    }

    /**
     * Calculates Term Frequency (TF)
     * <p>
     * Takes the number of times a term shows up in a document and divides it with
     * the total amount of words in the page
     * 
     * 
     * @param termCount Number of term occurrences
     * @param wordCount Total number of words
     * @return Term Frequency score
     */
    private Double calculateTF(int termCount, int wordCount) {
        return (double) termCount / wordCount;
    }

    /**
     * Calculates the Inverse Document Frequency (IDF)
     * <p>
     * Takes the number of pages in total and divides it by the number of pages
     * where the searchterm occur
     * 
     * @param totalPages    Total number of pages
     * @param pagesWithTerm Number of pages containing the term
     * @return IDF score
     */
    public Double calculateIDF(int totalPages, int pagesWithTerm) {
        return Math.log10(((double) totalPages / pagesWithTerm));
    }

}
