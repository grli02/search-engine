package searchengine;

import java.util.List;

public class Page {

  private List<String> page;
  private String title;
  private String url;
  private String pageID;
  private int wordCount;

  public Page(List<String> pageList) {

    this.page = pageList;
    this.url = pageList.get(0).substring(6);
    this.title = pageList.get(1);
    this.pageID = url+"*"+title;
    this.wordCount = pageList.size()-2;

  }

  public List<String> getPage() {
    return page;
  }

  public String getTitle() {
    return title;
  }

  public String getUrl() {
    return url;
  }

  public String getPageID(){
    return pageID;
  }

  public int getWordCount() {
    return wordCount;
  }

}
