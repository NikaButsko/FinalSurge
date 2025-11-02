package steps;

import dto.BikeWorkout;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.CalendarPage;
import pages.WorkoutDetailsPage;
import pages.WorkoutPage;

@Log4j2
public class BikeWorkoutStep {
    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public BikeWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    @Step("Creating Bike workout: {workout.name}")
    public WorkoutDetailsPage createBikeWorkout(BikeWorkout workout) {
        log.info("[STEP] Create Bike workout {}", workout.getName());
        calendarPage.waitUntilLoaded();
        log.info("[STEP] Submitting Bike workout {}", workout.getName());
        return workoutPage
                .open()
                .createBikeWorkout(workout)
                .isPageOpened();
    }
}