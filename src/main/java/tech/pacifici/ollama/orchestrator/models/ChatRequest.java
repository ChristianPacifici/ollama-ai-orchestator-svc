package tech.pacifici.ollama.orchestrator.models;

import lombok.Data;

@Data
public class ChatRequest {
    String message;
    String additionalContext;
}
