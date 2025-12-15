package tech.pacifici.ollama.orchestrator.controller;


import io.github.amithkoujalgi.ollama4j.core.OllamaAPI;
import io.github.amithkoujalgi.ollama4j.core.models.chat.OllamaChatMessageRole;
import io.github.amithkoujalgi.ollama4j.core.models.chat.OllamaChatRequestBuilder;
import io.github.amithkoujalgi.ollama4j.core.models.chat.OllamaChatRequestModel;
import io.github.amithkoujalgi.ollama4j.core.models.chat.OllamaChatResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.pacifici.ollama.orchestrator.models.ChatRequest;

@RestController
public class ChatControllerApi {

    @Value("${ollama.base-url:http://localhost:11434}")
    private String ollamaBaseUrl;

    private final OllamaAPI ollamaAPI;

    public ChatControllerApi() {
        this.ollamaAPI = new OllamaAPI(ollamaBaseUrl);
    }

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody ChatRequest request) {

        try {
            OllamaChatRequestModel requestModel = OllamaChatRequestBuilder.getInstance("qwen3:8b")

                    .withMessage(OllamaChatMessageRole.SYSTEM, buildPrompt())
                    .withMessage(OllamaChatMessageRole.USER, "Context:\n" + request.getAdditionalContext())
                    .withMessage(OllamaChatMessageRole.USER, "User prompt:\n" + request.getMessage())
                    .build();

            OllamaChatResult result = ollamaAPI.chat(requestModel);
            String finalResponse = result.getResponse();
            return ResponseEntity.ok(finalResponse);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }


    /*
        Used to setUp the initial context
     */
    private static String buildPrompt(){
        return "";
    }



}
