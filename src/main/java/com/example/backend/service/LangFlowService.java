package com.example.backend.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class LangFlowService {

    private final String BASE_URL = "http://localhost:7860/api/v1/run/";

    private final String FLOW_RESUME = "d2fe3a74-962f-4a2f-8983-9346fef6fc51";
    private final String API_KEY = "sk-cL8H9oae8QHLzMYTcZ74w_L_kWJQrRYb6i_OxGVCQpI"; // opcional

    public String resume(String text) {

        text = sanitizeText(text);

        return dispatchLangFlow(text, FLOW_RESUME);
    }

    private String dispatchLangFlow(String text, String flowId) {

        String url = BASE_URL + flowId + "?stream=false";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", API_KEY);

        Map<String, Object> body = new HashMap<>();
        body.put("input_value", text);
        body.put("input_type", "text");
        body.put("output_type", "text");
        body.put("session_id", "user-123");

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Object> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                request,
                Object.class);

        return extractText(response.getBody());
    }

    private String extractText(Object response) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.valueToTree(response);

            return node
                    .path("outputs").get(0)
                    .path("outputs").get(0)
                    .path("results")
                    .path("text")
                    .path("data")
                    .path("text")
                    .asText();

        } catch (Exception e) {
            return "Erro ao extrair resposta";
        }
    }

    private String sanitizeText(String text) {
        if (text == null)
            return "";

        return text
                .replaceAll("\\r\\n|\\r|\\n", " ")
                .trim();
    }
}