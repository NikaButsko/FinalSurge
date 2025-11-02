package dto;

import lombok.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Data
@Builder
public class CrossWorkout {

    @Builder.Default
    private String type = "Cross Training";
    @Builder.Default
    private String date = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
    @Builder.Default
    private String time = "04:00 PM";
    @Builder.Default
    private String name = "Default Cross Name";
    @Builder.Default
    private String description = "Default Cross Description";
    @Builder.Default
    private String distance = "10";
    @Builder.Default
    private String unit = "mi";
    @Builder.Default
    private String duration = "02:00:00";
    @Builder.Default
    private boolean checked = true;
    @Builder.Default
    private String place = "3";
    @Builder.Default
    private String age = "80";
    @Builder.Default
    private String mood = "Normal";
    @Builder.Default
    private String effort = "1 (Very Light)";
    @Builder.Default
    private String minRate = "50";
    @Builder.Default
    private String avgRate = "70";
    @Builder.Default
    private String maxRate = "90";
    @Builder.Default
    private String calories = "300";
}