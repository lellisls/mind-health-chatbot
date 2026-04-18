package com.lellisls.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;


@Entity
public class MessageHistory extends PanacheEntity {
    @Lob
    public String message;
    public CognitiveDistortion cognitiveDistortion;
    @Lob
    public String response;
    @CreationTimestamp
    public Instant timestamp;
}
