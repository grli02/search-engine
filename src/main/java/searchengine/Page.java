package searchengine;

import java.util.List;

/**
 * Represents a single web page
 * 
 * @author Group 29
 */

public class Page {

  private List<String> page;
  private String title;
  private String url;
  private String pageID;
  private int wordCount;

  /**
   * Constructs a Page from a list of page data.
   * <p>
   * Extracts URL, title, page ID, and word count.
   * 
   * @param pageList List containing page information
   */
  public Page(List<String> pageList) {

    this.page = pageList;
    this.url = pageList.get(0).substring(6);
    this.title = pageList.get(1);
    this.pageID = url + "*" + title;
    this.wordCount = pageList.size() - 2;

  }

  /**
   * Getter that returns the full page content.
   * 
   * @return List of page content lines
   */
  public List<String> getPage() {
    return page;
  }

  /**
   * Getter that returns the page title.
   * 
   * @return Page title as a string
   */
  public String getTitle() {
    return title;
  }

  /**
   * Getter that returns the page URL
   * 
   * @return Page URL as a string
   */
  public String getUrl() {
    return url;
  }

  /**
   * Getter that returns the page ID
   * 
   * @return Page ID combining URL and title as a string
   */
  public String getPageID() {
    return pageID;
  }

  /**
   * Getter that returns the number of words in the page
   * 
   * @return Word count as an integer
   */
  public int getWordCount() {
    return wordCount;
  }

}
