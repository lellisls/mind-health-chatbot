package com.lellisls;

import com.lellisls.ai.CognitiveDistortionService;
import com.lellisls.model.MessageEvaluation;
import com.lellisls.model.MessageHistory;
import io.quarkus.websockets.next.OnOpen;
import io.quarkus.websockets.next.OnTextMessage;
import io.quarkus.websockets.next.WebSocket;
import io.quarkus.websockets.next.WebSocketConnection;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Multi;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@WebSocket(path = "/ws/chat")
public class WebSocketChat {
    @Inject
    CognitiveDistortionService cognitiveDistortionService;

    @Inject
    WebSocketConnection connection;

//    @OnOpen
//    @Blocking
//    public MessageEvaluation chat(String message) {
//        var response = cognitiveDistortionService.analyseMessage(message);
//        var mh = new MessageHistory();
//        mh.message = message;
//        mh.cognitiveDistortion = response.distortion();
//        mh.response = response.response();
//        mh.persist();
//        return response;
//    }

    @OnTextMessage
    public Multi<String> onTextMessage(String message) {
        return cognitiveDistortionService.chat(message);
    }
}
