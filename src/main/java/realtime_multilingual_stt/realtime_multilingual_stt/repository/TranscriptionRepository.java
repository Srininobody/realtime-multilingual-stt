package realtime_multilingual_stt.realtime_multilingual_stt.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import realtime_multilingual_stt.realtime_multilingual_stt.model.Transcription;

import java.util.List;

public interface TranscriptionRepository extends JpaRepository<Transcription, Long> {
    List<Transcription> findAllByOrderByCreatedAtDesc();
    List<Transcription> findByContentContainingIgnoreCaseOrderByCreatedAtDesc(String keyword);
}
