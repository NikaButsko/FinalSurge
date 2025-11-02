package dto;

import lombok.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Data
@Builder
public class BikeWorkout {

    @Builder.Default
    private String type = "Bike";
    @Builder.Default
    private String date = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
    @Builder.Default
    private String time = "00:00";
    @Builder.Default
    private String name = "Default Bike Workout Name";
    @Builder.Default
    private String description = "Default Bike Workout Description";
    @Builder.Default
    private String distance = "1";
    @Builder.Default
    private String unit = "mi";
    @Builder.Default
    private String duration = "05:00";
    @Builder.Default
    private String gain = "300";
    @Builder.Default
    private String gainUnit = "ft";
    @Builder.Default
    private String loss = "100";
    @Builder.Default
    private String lossUnit = "ft";
    @Builder.Default
    private boolean checked = false;
    @Builder.Default
    private String place = "";
    @Builder.Default
    private String age = "";
    @Builder.Default
    private String mood = "Normal";
    @Builder.Default
    private String effort = "5 (Moderate)";
    @Builder.Default
    private String avgPower = "50";
    @Builder.Default
    private String maxPower = "100";
    @Builder.Default
    private String avgCadence = "30";
    @Builder.Default
    private String maxCadence = "70";
    @Builder.Default
    private String minRate = "55";
    @Builder.Default
    private String avgRate = "67";
    @Builder.Default
    private String maxRate = "80";
    @Builder.Default
    private String calories = "200";
}