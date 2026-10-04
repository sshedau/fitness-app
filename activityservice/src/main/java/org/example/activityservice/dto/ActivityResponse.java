package org.example.activityservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.activityservice.model.ActivityType;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ActivityResponse {
    private String id ;
    private String userId ;
    private ActivityType type ;
    private Integer duration ;
    private Integer caloriesBurned ;
    private LocalDateTime startTime ;
    private Map<String, Object> additionalMetrics ;
    private LocalDateTime createdAt ;
    private LocalDateTime updatedAt ;
}
