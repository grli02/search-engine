package searchengine;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.TestInstance.Lifecycle;

import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
import java.net.BindException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
//import java.nio.charset.StandardCharsets;
import java.util.Random;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

@TestInstance(Lifecycle.PER_CLASS)
public class WebServerTest {
    WebServer server = null;
//Fra før
    @BeforeAll
    void setUp() {
        try {
            var rnd = new Random();
            while (server == null) {
                try {
                    server = new WebServer(rnd.nextInt(60000) + 1024, "data/test-file.txt");
                } catch (BindException e) {
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    void tearDown() {
        server.server.stop(0);
        server = null;
    }

//Skal ændres, virker forkert? fra før

    @Test
    void lookupWebServer() {
        String baseURL = String.format("http://localhost:%d/search?q=", server.server.getAddress().getPort());
        assertEquals(
                "[{\"url\": \"http://page1.com\", \"title\": \"title1\"}, {\"url\": \"http://page2.com\", \"title\": \"title2\"}]",
                httpGet(baseURL + "word1"));
        assertEquals("[{\"url\": \"http://page1.com\", \"title\": \"title1\"}]",
                httpGet(baseURL + "word2"));
        assertEquals("[{\"url\": \"http://page2.com\", \"title\": \"title2\"}]",
                httpGet(baseURL + "word3"));
        assertEquals("[]",
                httpGet(baseURL + "word4"));
    }

    /* @Test
    void testGetFileValid() throws IOException {
        String filename = "testfile.txt";
        String content = "Test content for valid file";
        Files.write(Paths.get(filename), content.getBytes(StandardCharsets.UTF_8));

        byte[] fileContent = server.getFile(filename);

        assertNotNull(fileContent, "The file content should not be null");
        assertEquals(content, new String(fileContent, StandardCharsets.UTF_8), "The file content should match");

        Files.delete(Paths.get(filename));
    } */

    /* @Test
    void testGetFileInvalid() {
        byte[] fileContent = server.getFile("non_existing_file.txt");

        assertNotNull(fileContent, "The file content should not be null");
        assertEquals(0, fileContent.length, "The file content should be empty for an invalid file");
    } */


    //Fra før
    @Test
    public String httpGet(String url) {
        var uri = URI.create(url);
        var client = HttpClient.newHttpClient();
        var request = HttpRequest.newBuilder().uri(uri).GET().build();
        try {
            return client.send(request, BodyHandlers.ofString()).body();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Test
    void testRoutes() {
        String baseURL = String.format("http://localhost:%d", server.server.getAddress().getPort());

        String responseRoot = httpGet(baseURL + "/");
        assertNotNull(responseRoot, "Root route should respond");

        String responseSearch = httpGet(baseURL + "/search?q=word1");
        assertNotNull(responseSearch, "Search route should respond");

        String responseFavicon = httpGet(baseURL + "/favicon.ico");
        assertNotNull(responseFavicon, "Favicon route should respond");

        String responseJS = httpGet(baseURL + "/code.js");
        assertNotNull(responseJS, "JavaScript route should respond");

        String responseCSS = httpGet(baseURL + "/style.css");
        assertNotNull(responseCSS, "CSS route should respond");
    }
}
