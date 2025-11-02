package dto;

import lombok.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Data
@Builder
public final class StrengthWorkout {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    @Builder.Default
    private String type = "Strength Training";
    @Builder.Default
    private String date = LocalDate.now().format(DATE_FORMAT);
    @Builder.Default
    private String time = "00:00 AM";
    @Builder.Default
    private String name = "Default Strength Name";
    @Builder.Default
    private String description = "Default Strength Description";
    @Builder.Default
    private String duration = "";
    @Builder.Default
    private String mood = "Normal";
    @Builder.Default
    private String effort = "5 (Moderate)";
}