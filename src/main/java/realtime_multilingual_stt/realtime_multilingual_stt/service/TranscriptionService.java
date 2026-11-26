package realtime_multilingual_stt.realtime_multilingual_stt.service;



import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import realtime_multilingual_stt.realtime_multilingual_stt.dto.TranscriptionRequest;
import realtime_multilingual_stt.realtime_multilingual_stt.model.Transcription;
import realtime_multilingual_stt.realtime_multilingual_stt.repository.TranscriptionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TranscriptionService {

    private final TranscriptionRepository repository;

    @Transactional(readOnly = true)
    public List<Transcription> getAll(String search) {
        if (search != null && !search.trim().isEmpty()) {
            return repository.findByContentContainingIgnoreCaseOrderByCreatedAtDesc(search.trim());
        }
        return repository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public Transcription create(TranscriptionRequest request) {
        Transcription entity = Transcription.builder()
                .content(request.getContent().trim())
                .languageMode(request.getLanguageMode() != null && !request.getLanguageMode().isBlank()
                        ? request.getLanguageMode().trim()
                        : "Hindi + English (Multilingual)")
                .sourceMode(request.getSourceMode() != null && !request.getSourceMode().isBlank()
                        ? request.getSourceMode().trim()
                        : "REALTIME_MIC")
                .build();
        return repository.save(entity);
    }

    @Transactional
    public Transcription update(Long id, TranscriptionRequest request) {
        Transcription existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transcription not found with id: " + id));
        existing.setContent(request.getContent().trim());
        if (request.getLanguageMode() != null && !request.getLanguageMode().isBlank()) {
            existing.setLanguageMode(request.getLanguageMode().trim());
        }
        return repository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Transcription not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
