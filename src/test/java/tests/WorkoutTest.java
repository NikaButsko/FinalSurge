package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WorkoutTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void login() {
        loginPage.open();
        loginPage.login("hikkymeow69@gmail.com", "!VeBu!2222");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Календарь не отображен!");
    }

    @Test
    public void createRunWorkout() {
        String workoutName = "Evening Run";
        workoutPage.open();
        workoutPage.createRunWorkout(
                "Run",
                "10/27/2025",
                "07:30",
                "Evening Run",
                "Daily evening jog in the park",
                "5",
                "km",
                "05:00",
                true,
                "5",
                "30",
                "Good",
                "8 (Hard)",
                "60",
                "90",
                "120",
                "300");
        calendarPage.open();
        Assert.assertTrue(calendarPage.isWorkoutDisplayed(workoutName),
                "Тренировка " + workoutName + " не найдена в календаре!");
    }

    @Test
    public void createStrengthWorkout() {
        String workoutName = "Morning Body Strength";
        workoutPage.open();
        workoutPage.createStrengthWorkout(
                "10/28/2025",
                "05:00", workoutName,
                "Gym session with weights",
                "00:45:00",
                "Great",
                "1 (Very Light)");
        calendarPage.open();
        Assert.assertTrue(calendarPage.isWorkoutDisplayed(workoutName),
                "Тренировка " + workoutName + " не найдена в календаре!");
    }
}