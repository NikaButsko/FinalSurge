package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CalendarPage extends BasePage {

    public CalendarPage (WebDriver driver) {
        super(driver);
    }

    private final By CALENDAR_CONTENT = By.id("CalendarContent");
    private final String WORKOUT_LOCATOR = "//a[contains(@href, 'WorkoutDetails') and contains(., '%s')]";

    public void open() {
        driver.get("https://log.finalsurge.com/Calendar.cshtml");
    }

    public boolean isCalendarVisible() {
        return driver.findElement(CALENDAR_CONTENT).isDisplayed();
    }

    public boolean isWorkoutDisplayed(String workoutName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By workoutLocator = By.xpath(String.format(WORKOUT_LOCATOR, workoutName));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(workoutLocator));
            return driver.findElement(workoutLocator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}