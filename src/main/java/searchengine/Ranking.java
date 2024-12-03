package searchengine;

import java.io.IOException;
import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Ranking {
    List<String> listOfResults;
    List<String> rankedResults;

    public Ranking(String filename, String searchTerm) throws IOException {
        this.listOfResults = new QueryHandler(filename).listOfResults(searchTerm);
        this.rankedResults = new ArrayList<>();
    }

    

    public List<String> rank(){
        Map<Double, String> rankedMap = new TreeMap<>();

        for(Double rank : rankedMap.keySet()){
            rankedResults.add(rankedMap.get(rank));
        }

        Collections.reverse(rankedResults);

        return rankedResults;
    }



    // Term-frequency aka tf: 
    // number of times a term shows up in a document divided by the total amount of words
    // tf = #searchterm/#terms
    public void findTF(String searchTerm){
        

    }

    // Inverse document frequency aka idf:
    // idf = (number of pages) / (pages where searchterm is included)
    public Double findIDF(){
        int totalPages = 0; //getTotalPages from invertedIndex or use those given in the project description
        int pagesWithTerm = listOfResults.size();

        Double idf = Math.log(totalPages / pagesWithTerm);

        return idf;
    }

}
