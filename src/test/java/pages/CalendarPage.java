package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CalendarPage extends BasePage {

    public CalendarPage (WebDriver driver) {
        super(driver);
    }

    private final By CALENDAR_CONTENT = By.id("CalendarContent");
    private final String WORKOUT_LINK = "//a[contains(@href, 'WorkoutDetails') and contains(., '%s')]";

    public CalendarPage open() {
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
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}