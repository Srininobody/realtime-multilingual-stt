package realtime_multilingual_stt.realtime_multilingual_stt.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import realtime_multilingual_stt.realtime_multilingual_stt.dto.TranscriptionRequest;
import realtime_multilingual_stt.realtime_multilingual_stt.model.Transcription;
import realtime_multilingual_stt.realtime_multilingual_stt.service.TranscriptionService;

import java.util.List;

@RestController
@RequestMapping("/api/transcriptions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TranscriptionController {

    private final TranscriptionService service;

    @GetMapping
    public ResponseEntity<List<Transcription>> getAllTranscriptions(
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(service.getAll(search));
    }

    @PostMapping
    public ResponseEntity<Transcription> createTranscription(
            @Valid @RequestBody TranscriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transcription> updateTranscription(
            @PathVariable Long id,
            @Valid @RequestBody TranscriptionRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTranscription(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
