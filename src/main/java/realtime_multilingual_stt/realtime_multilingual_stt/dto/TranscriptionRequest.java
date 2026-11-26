package realtime_multilingual_stt.realtime_multilingual_stt.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TranscriptionRequest {

    @NotBlank(message = "Transcription content cannot be empty")
    private String content;

    private String languageMode = "Hindi + English (Multilingual)";

    private String sourceMode = "REALTIME_MIC";
}
