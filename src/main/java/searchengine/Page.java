package searchengine;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.io.IOException;

public class Page {

  private List<String> page;
  private String title;
  private String url;
  private int wordCount;

  public Page(List<String> pageList) throws IOException {

    this.page = pageList;
    this.url = pageList.get(0).substring(6);
    this.title = pageList.get(1);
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

  public int getWordCount() {
    return wordCount;
  }

}
