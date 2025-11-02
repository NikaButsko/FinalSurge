package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class CalendarPage extends BasePage {

    public CalendarPage (WebDriver driver) {
        super(driver);
    }

    private final By CALENDAR_CONTENT = By.id("CalendarContent");
    private final String WORKOUT_LINK = "//a[contains(@href, 'WorkoutDetails') and contains(., '%s')]";

    public CalendarPage open() {
        log.info("Opening Calendar page");
        driver.get("https://log.finalsurge.com/Calendar.cshtml");
        return this;
    }

    public CalendarPage waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CALENDAR_CONTENT));
        return this;
    }

    public boolean isCalendarVisible() {
        return driver.findElement(CALENDAR_CONTENT).isDisplayed();
    }

    public boolean isWorkoutDisplayed(String workoutName) {
        By workoutLocator = By.xpath(String.format(WORKOUT_LINK, workoutName));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(workoutLocator));
            log.info("Workout {} is displayed in the calendar", workoutName);
            return element.isDisplayed();
        } catch (Exception e) {
            log.warn("Workout {} is NOT displayed in the calendar", workoutName);
            return false;
        }
    }
}