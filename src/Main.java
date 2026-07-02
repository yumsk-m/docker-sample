import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);

        server.createContext("/", Main::handleHelloWorld);
        server.start();

        System.out.println("Server started: http://localhost:" + port);
    }

    private static void handleHelloWorld(HttpExchange exchange) throws IOException {
        String response = "Hello World";
        byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        exchange.sendResponseHeaders(200, responseBytes.length);

        try (OutputStream body = exchange.getResponseBody()) {
            body.write(responseBytes);
        }
    }
}
