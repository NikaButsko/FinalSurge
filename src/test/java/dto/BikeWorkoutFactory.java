package dto;

import com.github.javafaker.Faker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BikeWorkoutFactory {

    private BikeWorkoutFactory () {}

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    public static BikeWorkout getWorkout(String time, String duration) {
        Faker faker = new Faker();
        return BikeWorkout.builder()
                .type("Bike")
                .date(LocalDate.now().format(DATE_FORMAT))
                .time(time)
                .name(faker.esports().event())
                .description(faker.lorem().sentence(5))
                .distance(String.valueOf(faker.number().numberBetween(1,50)))
                .unit(faker.options().option("km", "mi"))
                .duration(duration)
                .gain(String.valueOf(faker.number().numberBetween(1,3000)))
                .gainUnit(faker.options().option("ft", "m"))
                .loss(String.valueOf(faker.number().numberBetween(1,1000)))
                .lossUnit(faker.options().option("ft", "m"))
                .checked(true)
                .place(String.valueOf(faker.number().numberBetween(1,60)))
                .age(String.valueOf(faker.number().numberBetween(18,85)))
                .mood(faker.options().option("Great","Good","Normal","Poor","Terrible"))
                .effort(faker.options().option("1 (Very Light)","2 (Light)", "3 (Light)","4 (Moderate)",
                        "5 (Moderate)","6 (Moderate)","7 (Hard)","8 (Hard)","9 (Very Hard)","10 (Max Effort)"))
                .avgPower(String.valueOf(faker.number().numberBetween(10,500)))
                .maxPower(String.valueOf(faker.number().numberBetween(500,1300)))
                .avgCadence(String.valueOf(faker.number().numberBetween(10,250)))
                .maxCadence(String.valueOf(faker.number().numberBetween(250,600)))
                .minRate(String.valueOf(faker.number().numberBetween(50,70)))
                .avgRate(String.valueOf(faker.number().numberBetween(70,150)))
                .maxRate(String.valueOf(faker.number().numberBetween(140,190)))
                .calories(String.valueOf(faker.number().numberBetween(50,1200)))
                .build();
    }
}