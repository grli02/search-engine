package searchengine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SearchTermHandler {

    List<String> formattedSearchTerm;
    List<List<String>> formattedORSearchTerm;
    
    public SearchTermHandler(String searchTerm){

        formattedSearchTerm = new ArrayList<>();
        formattedORSearchTerm = new ArrayList<>();

        format(searchTerm);
        formatOR(searchTerm);
    }

    private void format(String searchTerm){
        if(!searchTerm.contains("OR")){
            formattedSearchTerm = splitQuery(searchTerm.toLowerCase());
        } 
    }

    private void formatOR(String searchTerm){
        if(searchTerm.contains("OR")){
            List<String> orSearchTerms = new ArrayList<>();

            orSearchTerms = Arrays.asList(searchTerm.split(" OR "));

            for(String term : orSearchTerms){
                formattedORSearchTerm.add(splitQuery(term.toLowerCase()));
            }
        }
    }

    private List<String> splitQuery(String searchTerm) {
        List<String> queries = new ArrayList<>();

        searchTerm.toLowerCase().trim();

        if (!searchTerm.contains(" ")) {
            queries.add(searchTerm);
        } else if (searchTerm.contains(" ")) {
            queries = Arrays.asList(searchTerm.split(" "));
        }

        return queries;
    }

    public List<String> getFormattedSearchTerm() {
        return formattedSearchTerm;
    }

    public List<List<String>> getFormattedORSearchTerm() {
        return formattedORSearchTerm;
    }
}

