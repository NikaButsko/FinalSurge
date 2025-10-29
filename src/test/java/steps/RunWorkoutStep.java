package steps;

import dto.RunWorkout;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CalendarPage;
import pages.WorkoutPage;

public class RunWorkoutStep {

    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public RunWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    public RunWorkoutStep createRunWorkout(RunWorkout workout) {
        workoutPage.open()
                .createRunWorkout(workout)   // переход на WorkoutDetailsPage
                .isPageOpened();
        return this;
    }

    public RunWorkoutStep verifyWorkoutDisplayed(String workoutName) {
        calendarPage.open();
        Assert.assertTrue(
                calendarPage.isWorkoutDisplayed(workoutName),
                "Тренировка " + workoutName + " не найдена в календаре!"
        );
        return this;
    }
}