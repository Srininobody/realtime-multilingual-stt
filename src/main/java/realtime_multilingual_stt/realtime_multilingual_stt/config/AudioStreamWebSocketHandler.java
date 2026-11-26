package realtime_multilingual_stt.realtime_multilingual_stt.config;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.BinaryWebSocketHandler;
import realtime_multilingual_stt.realtime_multilingual_stt.service.AiAudioTranscriptionService;

import java.nio.ByteBuffer;

@Slf4j
@Component
@RequiredArgsConstructor
public class AudioStreamWebSocketHandler extends BinaryWebSocketHandler {

    private final AiAudioTranscriptionService aiService;

    @Override
    protected void handleBinaryMessage(WebSocketSession session, BinaryMessage message) throws Exception {
        ByteBuffer buf = message.getPayload();
        byte[] audioPayload = new byte[buf.remaining()];
        buf.get(audioPayload);

        String transcript = aiService.transcribeAudioChunk(audioPayload, "audio/webm");
        if (!transcript.isBlank() && session.isOpen()) {
            session.sendMessage(new TextMessage(transcript));
        }
    }
}
