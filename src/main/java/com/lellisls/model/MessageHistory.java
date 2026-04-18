package com.lellisls.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;


@Entity
public class MessageHistory extends PanacheEntity {
    @Column(columnDefinition = "TEXT")
    public String message;
    public CognitiveDistortion cognitiveDistortion;
    @Column(columnDefinition = "TEXT")
    public String response;
    @CreationTimestamp
    public Instant timestamp;
}
