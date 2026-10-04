package org.example.activityservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.activityservice.model.ActivityType;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {
    private String userId ;
    private ActivityType type ;
    private Integer duration ;
    private Integer caloriesBurned ;
    private LocalDateTime startTime ;
    private Map<String, Object> additionalMetrics ;
}
