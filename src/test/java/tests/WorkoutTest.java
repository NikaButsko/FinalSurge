package tests;

import dto.BikeWorkout;
import dto.CrossTrainingWorkout;
import dto.RunWorkout;
import dto.StrengthWorkout;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.WorkoutDetailsPage;

public class WorkoutTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void login() {
        loginPage.open()
                .isPageOpened()
                .login("hikkymeow69@gmail.com", "!VeBu!2222")
                .waitUntilLoaded();
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Calendar was not displayed!");
    }

    @Test
    @Description("Create and check workout with type Run")
    public void createRunWorkout() {
        RunWorkout workout = new RunWorkout(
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
        WorkoutDetailsPage detailsPage = workoutPage
                .open()
                .createRunWorkout(workout)
                .isPageOpened();
        Assert.assertTrue(detailsPage.getNameOfWorkout().contains(workout.getName()),
                "Expected: " + workout.getName() + ", Actual: " + detailsPage.getNameOfWorkout());
        calendarPage.open();
        Assert.assertTrue(calendarPage.isWorkoutDisplayed(workout.getName()),
                "Workout " + workout.getName() + " not found in Calendar!");
    }

    @Test
    @Description("Create and check workout with type Strength Training")
    public void createStrengthWorkout() {
        StrengthWorkout workout = new StrengthWorkout(
                "Strength Training",
                "10/28/2025",
                "05:00",
                "Strength Workout",
                "Gym session with weights",
                "00:45:00",
                "Great",
                "1 (Very Light)");
        WorkoutDetailsPage detailsPage = workoutPage
                .open()
                .createStrengthWorkout(workout)
                .isPageOpened();
        Assert.assertTrue(detailsPage.getNameOfWorkout().contains(workout.getName()),
                "Expected: " + workout.getName() + ", Actual: " + detailsPage.getNameOfWorkout());
        calendarPage.open();
        Assert.assertTrue(calendarPage.isWorkoutDisplayed(workout.getName()),
                "Workout " + workout.getName() + " not found in Calendar!");
    }

    @Test
    @Description("Create and check workout with type Cross Training")
    public void createCrossTrainingWorkout() {
        CrossTrainingWorkout workout = new CrossTrainingWorkout(
                "Cross Training",
                "10/31/2025",
                "15:45",
                "Monthly Cross Training",
                "A pleasant cross-country run through the evening forest",
                "30",
                "mi",
                "55:15",
                true,
                "1",
                "72",
                "Good",
                "4 (Moderate)",
                "60",
                "75",
                "90",
                "470");
        WorkoutDetailsPage detailsPage = workoutPage
                .open()
                .createCrossTrainingWorkout(workout)
                .isPageOpened();
        Assert.assertTrue(detailsPage.getNameOfWorkout().contains(workout.getName()),
                "Expected: " + workout.getName() + ", Actual: " + detailsPage.getNameOfWorkout());
        calendarPage.open();
        Assert.assertTrue(calendarPage.isWorkoutDisplayed(workout.getName()),
                "Workout " + workout.getName() + " not found in Calendar!");
    }

    @Test
    @Description("Create and check workout with type Bike")
    public void createBikeWorkout() {
        BikeWorkout workout = new BikeWorkout(
                "Bike",
                "10/30/2025",
                "04:30",
                "Weekly Bike training",
                "All-out cycling training",
                "15",
                "km",
                "01:30:30",
                "2200",
                "m",
                "500",
                "m",
                true,
                "27",
                "38",
                "Great",
                "10 (Max Effort)",
                "450",
                "900",
                "289",
                "430",
                "70",
                "118",
                "150",
                "1000");
        WorkoutDetailsPage detailsPage = workoutPage
                .open()
                .createBikeWorkout(workout)
                .isPageOpened();
        Assert.assertTrue(detailsPage.getNameOfWorkout().contains(workout.getName()),
                "Expected: " + workout.getName() + ", Actual: " + detailsPage.getNameOfWorkout());
        calendarPage.open();
        Assert.assertTrue(
                calendarPage.isWorkoutDisplayed(workout.getName()) ||
                        calendarPage.isWorkoutDisplayed(workout.getType() + ": " + workout.getName()),
                "Workout " + workout.getName() + " not found in Calendar!"
        );
    }
}