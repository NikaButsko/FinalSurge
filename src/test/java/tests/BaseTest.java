package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.CalendarPage;
import pages.LoginPage;
import pages.WorkoutDetailsPage;
import pages.WorkoutPage;
import steps.*;

import java.time.Duration;
import java.util.HashMap;

public class BaseTest {

    protected WebDriver driver;
    protected CalendarPage calendarPage;
    protected LoginPage loginPage;
    protected WorkoutPage workoutPage;
    protected StrengthWorkoutStep strengthWorkoutStep;
    protected LoginStep loginStep;
    protected RunWorkoutStep runWorkoutStep;
    protected CrossWorkoutStep crossWorkoutStep;
    protected BikeWorkoutStep bikeWorkoutStep;

    @Parameters({"browser"})
    @BeforeMethod (alwaysRun = true)
    public void setup(@Optional("chrome") String browser, ITestContext context) {
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            HashMap<String, Object> chromePrefs = new HashMap<>();
            chromePrefs.put("credentials_enable_service", false);
            chromePrefs.put("profile.password_manager_enabled", false);
            chromePrefs.put("profile.default_content_setting_values.notifications", 2);
            chromePrefs.put("profile.default_content_setting_values.popups", 0);
            chromePrefs.put("password_manager_leak_detection_enabled", false); //Отключает проверку паролей на утечку
            options.setExperimentalOption("prefs", chromePrefs);
            options.addArguments("--incognito");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-infobars");

            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        context.setAttribute("driver", driver);
        calendarPage = new CalendarPage(driver);
        loginPage = new LoginPage(driver);
        workoutPage = new WorkoutPage(driver);
        strengthWorkoutStep = new StrengthWorkoutStep(driver);
        runWorkoutStep = new RunWorkoutStep(driver);
        crossWorkoutStep = new CrossWorkoutStep(driver);
        bikeWorkoutStep = new BikeWorkoutStep(driver);
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void verifyWorkoutCreated(String workoutName, SoftAssert softAssert, WorkoutDetailsPage detailsPage) {
        softAssert.assertTrue(detailsPage.getNameOfWorkout().contains(workoutName),
                "Expected: " + workoutName + ", Actual: " + detailsPage.getNameOfWorkout());

        calendarPage.open();
        softAssert.assertTrue(calendarPage.isWorkoutDisplayed(workoutName),
                "Workout " + workoutName + " not found in Calendar!");
    }
}