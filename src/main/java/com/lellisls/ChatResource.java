package com.lellisls;

import com.lellisls.ai.CognitiveDistortionService;
import com.lellisls.model.CognitiveDistortion;
import com.lellisls.model.MessageEvaluation;
import com.lellisls.model.MessageHistory;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.time.Instant;

@Path("/chat")
public class ChatResource {

    @Inject
    CognitiveDistortionService cognitiveDistortionService;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public MessageEvaluation chat(String message) {
        var response = cognitiveDistortionService.analyseMessage(message);
        var mh = new MessageHistory();
        mh.message = message;
        mh.cognitiveDistortion = response.distortion();
        mh.response = response.response();
        mh.persist();
        return response;
    }
}
