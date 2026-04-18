package com.lellisls.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;


@Entity
public class MessageHistory extends PanacheEntity {
    public String message;
    public CognitiveDistortion cognitiveDistortion;
    @CreationTimestamp
    public Instant timestamp;
}
