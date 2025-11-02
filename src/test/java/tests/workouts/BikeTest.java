package tests.workouts;

import data.DataProviders;
import dto.BikeWorkout;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.WorkoutDetailsPage;
import tests.BaseTest;

public class BikeTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void login() {
        loginStep.login("hikkymeow69@gmail.com", "Very45Secure666Pass!");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Calendar was not displayed!");
    }

    @Test(testName = "Creating full workout 'Bike'",
            description = "Checking successfully created workout 'Bike' with full data fields")
    public void createBikeWorkout() {
        SoftAssert softAssert = new SoftAssert();
        BikeWorkout bikeWorkout = BikeWorkout.builder()
                .type("Bike")
                .date("11/05/2025")
                .time("15:00")
                .name("Cycling on forest roads")
                .description("A leisurely bike ride through a fresh pine forest, with steep climbs and elevation gains")
                .distance("40")
                .unit("km")
                .duration("01:30:00")
                .gain("1000")
                .gainUnit("m")
                .loss("200")
                .lossUnit("m")
                .checked(true)
                .place("1")
                .age("30")
                .mood("Good")
                .effort("3 (Light)")
                .avgPower("500")
                .maxPower("880")
                .avgCadence("120")
                .maxCadence("355")
                .minRate("80")
                .avgRate("100")
                .maxRate("120")
                .calories("450")
                .build();
        WorkoutDetailsPage detailsPage = bikeWorkoutStep.createBikeWorkout(bikeWorkout);
        verifyWorkoutCreated(bikeWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(testName = "Creating workout 'Bike' by default",
            description = "Checking successfully created workout 'Bike' with default values")
    public void createBikeWorkoutWithoutData() {
        SoftAssert softAssert = new SoftAssert();
        BikeWorkout bikeWorkout = BikeWorkout.builder().build();
        WorkoutDetailsPage detailsPage = bikeWorkoutStep.createBikeWorkout(bikeWorkout);
        verifyWorkoutCreated(bikeWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }

    @Test(dataProvider = "bikeWorkoutData", dataProviderClass = DataProviders.class)
    public void createBikeWorkoutFaker(BikeWorkout bikeWorkout) {
        SoftAssert softAssert = new SoftAssert();
        WorkoutDetailsPage detailsPage = bikeWorkoutStep.createBikeWorkout(bikeWorkout);
        verifyWorkoutCreated(bikeWorkout.getName(), softAssert, detailsPage);
        softAssert.assertAll();
    }
}