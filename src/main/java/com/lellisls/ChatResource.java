package com.lellisls;

import com.lellisls.model.CognitiveDistortion;
import com.lellisls.model.MessageHistory;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.time.Instant;

@Path("/chat")
public class ChatResource {

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public MessageHistory chat(String message) {
        MessageHistory mh = new MessageHistory();
        mh.message = message;
        mh.timestamp = Instant.now();
        mh.cognitiveDistortion = CognitiveDistortion.NONE;
        return mh;
    }
}
