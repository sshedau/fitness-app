package org.example.activityservice.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.example.activityservice.dto.ActivityRequest;
import org.example.activityservice.dto.ActivityResponse;
import org.example.activityservice.model.Activity;
import org.example.activityservice.repository.ActivityRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository ;
    private final UserValidationService userValidationService ;
    private final RabbitTemplate rabbitTemplate ;

    @Value("${rabbitmq.exchange.name}")
    private String exchange ;

    @Value("${rabbitmq.routing.key}")
    private String routingKey ;

    public ActivityResponse trackActivity(ActivityRequest activityRequest) {

        boolean isValidUser = userValidationService.validateUser(activityRequest.getUserId()) ;
        if(!isValidUser) {
            throw new RuntimeException("Invalid User: " + activityRequest.getUserId()) ;
        }

        Activity activity = Activity.builder()
                .userId(activityRequest.getUserId())
                .type(activityRequest.getType())
                .duration(activityRequest.getDuration())
                .caloriesBurned(activityRequest.getCaloriesBurned())
                .startTime(activityRequest.getStartTime())
                .additionalMetrics(activityRequest.getAdditionalMetrics())
                .build() ;
        Activity savedActivity = activityRepository.save(activity) ;

        // Publish to RabbitMQ for AI Processing
        try {
            rabbitTemplate.convertAndSend(exchange, routingKey, savedActivity);
        }
        catch (Exception e) {
            log.error("Failed to publish activity to RabbitMQ: ", e) ;
        }

        return mapActivityToActivityResponse(savedActivity) ;
    }

    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId) ;
        return activities.stream()
                .map(this::mapActivityToActivityResponse)
                .collect(Collectors.toList()) ;
    }

    public ActivityResponse getActivityById(String activityId) {
        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() ->
                        new RuntimeException("Activity with ID: " + activityId + " not found !")
                ) ;
        return mapActivityToActivityResponse(activity) ;
    }

    // Mappers
    public ActivityResponse mapActivityToActivityResponse(Activity activity) {
        ActivityResponse activityResponse = ActivityResponse.builder()
                .id(activity.getId())
                .userId(activity.getUserId())
                .type(activity.getType())
                .duration(activity.getDuration())
                .caloriesBurned(activity.getCaloriesBurned())
                .startTime(activity.getStartTime())
                .additionalMetrics(activity.getAdditionalMetrics())
                .createdAt(activity.getCreatedAt())
                .updatedAt(activity.getUpdatedAt())
                .build() ;
        return activityResponse ;
    }
}
