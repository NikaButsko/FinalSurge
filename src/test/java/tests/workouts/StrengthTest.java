package tests.workouts;

import data.DataProviders;
import dto.StrengthWorkout;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.WorkoutDetailsPage;
import tests.BaseTest;

public class StrengthTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void login() {
        loginStep.login("hikkymeow69@gmail.com", "Very45Secure666Pass!");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Calendar was not displayed!");
    }

    @Test(testName = "Creating full workout 'Strength Training'",
            description = "Checking successfully created workout 'Strength Training with full data fields")
    public void createStrengthWorkout() {
        SoftAssert softAssert = new SoftAssert();
        StrengthWorkout strengthWorkout = StrengthWorkout.builder()
                .type("StrengthTraining")
                .date("10/31/2025")
                .name("Body stretching")
                .description("Stretching muscles using Pilates and yoga techniques")
                .time("19:00")
                .duration("01:15:00")
                .mood("Great")
                .effort("8 (Hard)")
                .build();
        WorkoutDetailsPage detailsPage = strengthWorkoutStep.createStrengthWorkout(strengthWorkout);
        verifyWorkoutCreated(strengthWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(testName = "Creating workout 'Strength Training' by default",
            description = "Checking successfully created workout 'Strength Training' with default values")
    public void createStrengthWorkoutWithoutData() {
        SoftAssert softAssert = new SoftAssert();
        StrengthWorkout strengthWorkout = StrengthWorkout.builder().build();
        WorkoutDetailsPage detailsPage = strengthWorkoutStep.createStrengthWorkout(strengthWorkout);
        verifyWorkoutCreated(strengthWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(dataProvider = "strengthWorkoutData", dataProviderClass = DataProviders.class)
    public void createStrengthWorkoutFaker(StrengthWorkout strengthWorkout) {
        SoftAssert softAssert = new SoftAssert();
        WorkoutDetailsPage detailsPage = strengthWorkoutStep.createStrengthWorkout(strengthWorkout);
        verifyWorkoutCreated(strengthWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }
}