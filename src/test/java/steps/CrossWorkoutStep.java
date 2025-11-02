package steps;

import dto.CrossWorkout;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.CalendarPage;
import pages.WorkoutDetailsPage;
import pages.WorkoutPage;

@Log4j2
public class CrossWorkoutStep {

    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public CrossWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    @Step("Creating Cross workout: {workout.name}")
    public WorkoutDetailsPage createCrossWorkout(CrossWorkout workout) {
        log.info("[STEP] Create Cross workout {}", workout.getName());
        calendarPage.waitUntilLoaded();
        log.info("[STEP] Submitting Cross workout {}", workout.getName());
        return workoutPage
                .open()
                .createCrossWorkout(workout)
                .isPageOpened();
    }
}