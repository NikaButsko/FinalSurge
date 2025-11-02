package dto;

import com.github.javafaker.Faker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StrengthWorkoutFactory {

    private StrengthWorkoutFactory() {}

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    public static StrengthWorkout getWorkout(String time, String duration) {
        Faker faker = new Faker();
        return StrengthWorkout.builder()
                .type("Strength Training")
                .date(LocalDate.now().format(DATE_FORMAT))
                .time(time)
                .name(faker.esports().event())
                .description(faker.lorem().sentence(4))
                .duration(duration)
                .mood(faker.options().option("Great","Good","Normal","Poor","Terrible"))
                .effort(faker.options().option("1 (Very Light)","2 (Light)", "3 (Light)","4 (Moderate)",
                        "5 (Moderate)","6 (Moderate)","7 (Hard)","8 (Hard)","9 (Very Hard)","10 (Max Effort)"))
                .build();
    }
}