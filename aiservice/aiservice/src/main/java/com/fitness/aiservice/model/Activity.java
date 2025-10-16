package com.fitness.aiservice.model;

import com.fitness.activityservice.model.ActivityType;
import com.fitness.activityservice.util.MapToJsonConverter;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import java.time.LocalDateTime;
import java.util.Map;


@Data
public class Activity {
    private String id;
    private String userId;
    private ActivityType type;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;

    // 👇 this stores JSON inside one column, no extra table
    @Convert(converter = MapToJsonConverter.class)
    @Column(name = "metrics", columnDefinition = "TEXT")
    private Map<String, Object> additionalMetrics;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
