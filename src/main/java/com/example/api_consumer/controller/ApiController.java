package com.example.api_consumer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.JsonNode;


import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Controller
public class ApiController {

    private final HttpClient client = HttpClient.newHttpClient();

    @GetMapping("/")
    public String index() {
        return "index"; // shows the home page
    }

    @GetMapping("/fetch")
    public String fetchApi(@RequestParam("url") String apiUrl, Model model) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .GET()
                    .header("User-Agent", "Java-HttpClient")
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            int status = response.statusCode();
            String body = response.body();
            String formattedJson;
            try {
                ObjectMapper mapper = new ObjectMapper();
                JsonNode jsonNode = mapper.readTree(body);
                ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();
                formattedJson = writer.writeValueAsString(jsonNode);
            } catch (Exception ex) {
                // Fallback if not JSON (plain text or HTML)
                formattedJson = body;
            }

            model.addAttribute("url", apiUrl);
            model.addAttribute("status", status);
            model.addAttribute("responseBody", formattedJson);

        } catch (Exception e) {
            model.addAttribute("error", "Error fetching API: " + e.getMessage());
        }

        return "index";
    }

}
