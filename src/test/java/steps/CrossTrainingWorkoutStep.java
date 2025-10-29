package steps;

import dto.StrengthWorkout;
import org.openqa.selenium.WebDriver;
import pages.CalendarPage;
import pages.WorkoutPage;

public class CrossTrainingWorkoutStep {

    CalendarPage calendarPage;
    WorkoutPage workoutPage;

    public CrossTrainingWorkoutStep(WebDriver driver) {
        calendarPage = new CalendarPage(driver);
        workoutPage = new WorkoutPage(driver);
    }

    public void createCrossTrainingWorkout(StrengthWorkout workout) {
        calendarPage.waitUntilLoaded();
        workoutPage.createStrengthWorkout(workout);
    }
}
