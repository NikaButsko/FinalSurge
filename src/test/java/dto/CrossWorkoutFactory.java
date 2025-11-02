package dto;

import com.github.javafaker.Faker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CrossWorkoutFactory {

    private CrossWorkoutFactory () {}

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    public static CrossWorkout getWorkout(String time, String duration) {
        Faker faker = new Faker();
        return CrossWorkout.builder()
                .type("Cross")
                .date(LocalDate.now().format(DATE_FORMAT))
                .time(time)
                .name(faker.esports().event())
                .description(faker.lorem().sentence(5))
                .distance(String.valueOf(faker.number().numberBetween(1,60)))
                .unit(faker.options().option("km", "mi"))
                .duration(duration)
                .checked(true)
                .place(String.valueOf(faker.number().numberBetween(1,60)))
                .age(String.valueOf(faker.number().numberBetween(18,85)))
                .mood(faker.options().option("Great","Good","Normal","Poor","Terrible"))
                .effort(faker.options().option("1 (Very Light)","2 (Light)", "3 (Light)","4 (Moderate)",
                        "5 (Moderate)","6 (Moderate)","7 (Hard)","8 (Hard)","9 (Very Hard)","10 (Max Effort)"))
                .minRate(String.valueOf(faker.number().numberBetween(50,70)))
                .avgRate(String.valueOf(faker.number().numberBetween(70,150)))
                .maxRate(String.valueOf(faker.number().numberBetween(140,190)))
                .calories(String.valueOf(faker.number().numberBetween(50,1200)))
                .build();
    }
}