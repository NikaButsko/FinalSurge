package tests.workouts;

import data.DataProviders;
import dto.RunWorkout;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.WorkoutDetailsPage;
import tests.BaseTest;

public class RunTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void login() {
        loginStep.login("hikkymeow69@gmail.com", "Very45Secure666Pass!");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Calendar was not displayed!");
    }

    @Test(testName = "Creating full workout 'Run'",
            description = "Checking successfully created workout 'Run' with full data fields")
    public void createRunWorkout() {
        SoftAssert softAssert = new SoftAssert();
        RunWorkout runWorkout = RunWorkout.builder()
                .type("Run")
                .date("10/31/2025")
                .time("12:00")
                .name("Fitness with weight")
                .description("Light weight, baby")
                .distance("5")
                .unit("km")
                .duration("30:00")
                .checked(true)
                .place("6")
                .age("26")
                .mood("Great")
                .effort("9 (Very Hard)")
                .minRate("80")
                .avgRate("85")
                .maxRate("110")
                .calories("330")
                .build();
        WorkoutDetailsPage detailsPage = runWorkoutStep.createRunWorkout(runWorkout);
        verifyWorkoutCreated(runWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(testName = "Creating workout 'Run' by default",
            description = "Checking successfully created workout 'Run' with default values")
    public void createRunWorkoutWithoutData() {
        SoftAssert softAssert = new SoftAssert();
        RunWorkout runWorkout = RunWorkout.builder().build();
        WorkoutDetailsPage detailsPage = runWorkoutStep.createRunWorkout(runWorkout);
        verifyWorkoutCreated(runWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(dataProvider = "runWorkoutData", dataProviderClass = DataProviders.class)
    public void createRunWorkoutFaker(RunWorkout runWorkout) {
        SoftAssert softAssert = new SoftAssert();
        WorkoutDetailsPage detailsPage = runWorkoutStep.createRunWorkout(runWorkout);
        verifyWorkoutCreated(runWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }
}