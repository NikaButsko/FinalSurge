package dto;

import lombok.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Data
@Builder
public final class RunWorkout {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    @Builder.Default
    private String type = "Run";
    @Builder.Default
    private String date = LocalDate.now().format(DATE_FORMAT);
    @Builder.Default
    private String time = "10:00 AM";
    @Builder.Default
    private String name = "Default Run Name";
    @Builder.Default
    private String description = "Default Run Description";
    @Builder.Default
    private String distance = "2";
    @Builder.Default
    private String unit = "km";
    @Builder.Default
    private String duration = "10:00";
    @Builder.Default
    private boolean checked = false;
    @Builder.Default
    private String place = "1";
    @Builder.Default
    private String age = "17";
    @Builder.Default
    private String mood = "Normal";
    @Builder.Default
    private String effort = "4 (Moderate)";
    @Builder.Default
    private String minRate = "60";
    @Builder.Default
    private String avgRate = "75";
    @Builder.Default
    private String maxRate = "90";
    @Builder.Default
    private String calories = "100";
}