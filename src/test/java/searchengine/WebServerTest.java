package searchengine;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.TestInstance.Lifecycle;

import java.io.IOException;
import java.net.BindException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Random;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

@TestInstance(Lifecycle.PER_CLASS)
public class WebServerTest {
    WebServer server = null;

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
