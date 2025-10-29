package steps;

import dto.StrengthWorkout;
import org.openqa.selenium.WebDriver;
import pages.CalendarPage;
import pages.WorkoutPage;

public class StrengthWorkoutStep {

    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public StrengthWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    public void createStrengthWorkout(StrengthWorkout workout) {
        calendarPage.waitUntilLoaded();
        workoutPage.createStrengthWorkout(workout);
    }
}