package com.lellisls.persistence;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class DatabaseChatStore implements ChatMemoryStore {
    Logger logger = Logger.getLogger(DatabaseChatStore.class.getName());
    @Override
    @Transactional
    public List<ChatMessage> getMessages(Object o) {
        ChatSessionEntity chatSession = ChatSessionEntity.findById(o);
        if(chatSession == null || chatSession.messageJson == null)
        {
            return List.of();
        }
        return ChatMessageDeserializer.messagesFromJson(chatSession.messageJson);
    }

    @Override
    @Transactional
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        ChatSessionEntity chatSession = ChatSessionEntity.findById(memoryId);
        if(chatSession == null) {
            chatSession = new ChatSessionEntity();
            chatSession.id = memoryId.toString();
        }
        chatSession.messageJson = ChatMessageSerializer.messagesToJson(messages);
        logger.info("Saving messages to session: " + chatSession.id);
        logger.info(chatSession.messageJson);
        chatSession.persist();
    }

    @Override
    @Transactional
    public void deleteMessages(Object messageId) {
        ChatSessionEntity.deleteById(messageId);
    }
}
