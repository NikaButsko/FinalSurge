package steps;

import dto.StrengthWorkout;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.CalendarPage;
import pages.WorkoutDetailsPage;
import pages.WorkoutPage;

 @Log4j2
public class StrengthWorkoutStep {

    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public StrengthWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    @Step("Creating Strength workout: {workout.name}")
    public WorkoutDetailsPage createStrengthWorkout(StrengthWorkout workout) {
        log.info("[STEP] Create Strength workout {}", workout.getName());
        calendarPage.waitUntilLoaded();
        log.info("[STEP] Submitting Strength workout {}", workout.getName());
        return workoutPage
                .open()
                .createStrengthWorkout(workout)
                        .isPageOpened();
    }
}