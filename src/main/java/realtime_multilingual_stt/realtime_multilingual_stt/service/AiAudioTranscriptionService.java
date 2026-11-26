package realtime_multilingual_stt.realtime_multilingual_stt.service;

//Updated for Spring Boot 4 / Jackson 3

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.Base64;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class AiAudioTranscriptionService {

    @Value("${ai.stt.gemini-api-key:}")
    private String geminiApiKey;

    private final RestClient restClient = RestClient.create();
    private final JsonMapper jsonMapper = JsonMapper.builder().build();

    public String transcribeAudioChunk(byte[] audioBytes, String mimeType) {
        if (geminiApiKey == null || geminiApiKey.isBlank() || audioBytes == null || audioBytes.length == 0) {
            return "";
        }

        try {
            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + geminiApiKey;
            String base64Audio = Base64.getEncoder().encodeToString(audioBytes);

            Map<String, Object> body = Map.of(
                    "contents", List.of(
                            Map.of("parts", List.of(
                                    Map.of("text", "Transcribe this spoken audio accurately in real-time. The speaker may mix Hindi and English (Hinglish). Return ONLY the exact spoken words without commentary."),
                                    Map.of("inline_data", Map.of(
                                            "mime_type", mimeType != null ? mimeType : "audio/webm",
                                            "data", base64Audio
                                    ))
                            ))
                    )
            );

            String responseBody = restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(String.class);

            JsonNode root = jsonMapper.readTree(responseBody);
            JsonNode textNode = root.path("candidates").path(0).path("content").path("parts").path(0).path("text");
            return textNode.isMissingNode() ? "" : textNode.asString().trim();
        } catch (Exception e) {
            log.warn("Audio chunk transcription skipped/failed: {}", e.getMessage());
            return "";
        }
    }
}
