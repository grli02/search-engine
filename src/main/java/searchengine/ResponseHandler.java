package searchengine;

// //import java.io.FileNotFoundException;
// //import java.io.IOException;
// //import java.net.InetSocketAddress;
// import java.nio.charset.Charset;
// import java.nio.charset.StandardCharsets;
// //import java.nio.file.Files;
// //import java.nio.file.Paths;
// //import java.util.ArrayList;
// //import java.util.Collection;
// //import java.util.HashSet;
// //import java.util.List;
// //import java.util.Collections;
// //import java.util.List;

// import com.sun.net.httpserver.HttpExchange;
// import com.sun.net.httpserver.HttpServer;

// //STATIC?
// public class ResponseHandler{
//     private static final Charset CHARSET = StandardCharsets.UTF_8;

//     public void respond(HttpExchange io, int code, String mime, byte[] response) {
//         try {
//             io.getResponseHeaders()
//                     .set("Content-Type", String.format("%s; charset=%s", mime, CHARSET.name()));
//             io.sendResponseHeaders(200, response.length);
//             io.getResponseBody().write(response);
//         } catch (Exception e) {
//             //e.printStackTrace(); /*maybe???*/ 
//         } finally {
//             io.close();
//         }
//     }
// }
