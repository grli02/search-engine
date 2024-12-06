package searchengine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Ranker {
    private List<String> rankedResults;
    private InvertedIndex invertedIndex;
    //private SearchTermHandler searchTermHandler;

    
    public Ranker(InvertedIndex invertedIndex) {
        rankedResults = new ArrayList<>();
        
        this.invertedIndex = invertedIndex;
    }

    public List<String> rank(String searchTerm, Pages pages, List<String> listOfResults) {

        Map<String, Double> rankedMap = createRankedMap(searchTerm, pages, listOfResults);

        rankedResults = rankedMap.entrySet().stream()
                                .sorted(Entry.<String,Double>comparingByValue()
                                .reversed()).map(Entry::getKey)
                                .toList();              

        return rankedResults;
    }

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

                    if(score > rankedMap.get(result)){
                        rankedMap.put(result, score);
                    }
                }
            }
        }
        return rankedMap;
    }

    private Double calculateScore(Pages pages, List<String> searchTerms, String result){
        Double scoreSum = 0.0;

        for (String term : searchTerms) {
            Double idf = calculateIDF(pages.getPages().size(), invertedIndex.getInvertedIndex().get(term).size());
            
            for (Page page : pages.getPages()) {
                if (result.equals(page.getPageID())) {
                    Double tf = calculateTF(termCounter(term, page), page.getWordCount());

                    scoreSum += tf*idf;
                }
            }
        }

        return scoreSum;
    }

    private int termCounter(String term, Page page) {
        int termCountPerPage = 0;
        for (String word : page.getPage()) {
            if (term.equals(word)) {
                termCountPerPage++;
            }
        }
        return termCountPerPage;
    }

    // Term-frequency aka tf:
    // number of times a term shows up in a document divided by the total amount of
    // words
    // tf = #searchterm/#terms
    private Double calculateTF(int termCount, int wordCount) {
        return (double) termCount / wordCount;
    }

    // Inverse document frequency aka idf:
    // number of pages in total divided by the number of pages where the searchterm
    // is found
    // idf = (number of pages) / (pages where searchterm is included)
    public Double calculateIDF(int totalPages, int pagesWithTerm) {
        return Math.log10(((double) totalPages / pagesWithTerm));
    }

}
