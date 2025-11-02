package steps;

import dto.RunWorkout;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.CalendarPage;
import pages.WorkoutDetailsPage;
import pages.WorkoutPage;

@Log4j2
public class RunWorkoutStep {

    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public RunWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    @Step("Creating Run workout: {workout.name}")
    public WorkoutDetailsPage createRunWorkout(RunWorkout workout) {
        log.info("[STEP] Create Run workout {}", workout.getName());
        calendarPage.waitUntilLoaded();
        log.info("[STEP] Submitting Run workout {}", workout.getName());
        return workoutPage
                .open()
                .createRunWorkout(workout)
                .isPageOpened();
    }
}