package tests.workouts;

import data.DataProviders;
import dto.CrossWorkout;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.WorkoutDetailsPage;
import tests.BaseTest;

public class CrossTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void login() {
        loginStep.login("hikkymeow69@gmail.com", "Very45Secure666Pass!");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Calendar was not displayed!");
    }

    @Test(testName = "Creating full workout 'Cross'",
            description = "Checking successfully created workout 'Cross' with full data fields")
    public void createCrossWorkout() {
        SoftAssert softAssert = new SoftAssert();
        CrossWorkout crossWorkout = CrossWorkout.builder()
                .type("Cross")
                .date("11/07/2025")
                .time("06:00")
                .name("November Rating Cross")
                .description("An evening cross-country run through a foggy English park")
                .distance("25")
                .unit("km")
                .duration("04:30:00")
                .checked(true)
                .place("28")
                .age("45")
                .mood("Normal")
                .effort("10 (Max Effort)")
                .minRate("80")
                .avgRate("110")
                .maxRate("140")
                .calories("840")
                .build();
        WorkoutDetailsPage detailsPage = crossWorkoutStep.createCrossWorkout(crossWorkout);
        verifyWorkoutCreated(crossWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(testName = "Creating workout 'Cross' by default",
            description = "Checking successfully created workout 'Cross' with default values")
    public void createCrossWorkoutWithoutData() {
        SoftAssert softAssert = new SoftAssert();
        CrossWorkout crossWorkout = CrossWorkout.builder().build();
        WorkoutDetailsPage detailsPage = crossWorkoutStep.createCrossWorkout(crossWorkout);
        verifyWorkoutCreated(crossWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(dataProvider = "crossWorkoutData", dataProviderClass = DataProviders.class)
    public void createCrossWorkoutFaker(CrossWorkout crossWorkout) {
        SoftAssert softAssert = new SoftAssert();
        WorkoutDetailsPage detailsPage = crossWorkoutStep.createCrossWorkout(crossWorkout);
        verifyWorkoutCreated(crossWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }
}