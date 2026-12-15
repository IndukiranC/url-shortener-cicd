package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
@RestController
public class UrlShortenerApp {

    private final Map<String, String> urlStore = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        SpringApplication.run(UrlShortenerApp.class, args);
    }

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        return """
            <html>
            <head><title>Team URL Shortener</title></head>
            <body style="font-family: Arial; max-width: 500px; margin: 60px auto; text-align: center;">
                <h2>Team URL Shortener Web App</h2>
                <input id="urlInput" type="text" placeholder="https://example.com" style="width: 70%; padding: 8px;" />
                <button onclick="shortenUrl()" style="padding: 8px 14px;">Shorten</button>
                <p id="result" style="margin-top: 20px; font-weight: bold;"></p>
                <script>
                    async function shortenUrl() {
                        const url = document.getElementById('urlInput').value;
                        const res = await fetch('/api/shorten?url=' + encodeURIComponent(url), { method: 'POST' });
                        const data = await res.json();
                        document.getElementById('result').innerHTML =
                            'Short URL: <a href="/' + data.code + '" target="_blank">http://localhost:8080/' + data.code + '</a>';
                    }
                </script>
            </body>
            </html>
            """;
    }

    @PostMapping("/api/shorten")
    public Map<String, String> shorten(@RequestParam String url) {
        String code = UUID.randomUUID().toString().substring(0, 6);
        urlStore.put(code, url);
        return Map.of("code", code, "originalUrl", url);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        String target = urlStore.get(code);
        if (target == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(302).location(URI.create(target)).build(); //nothing
    }
}
