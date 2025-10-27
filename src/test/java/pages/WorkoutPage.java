package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import wrappers.*;
import java.time.Duration;

public class WorkoutPage extends BasePage {

    public WorkoutPage(WebDriver driver) {
        super(driver);
    }

    public final String WORKOUT_ADD = "//a[contains(@class,'typeselector') and normalize-space(.)='%s']";
    private final By SAVE_BUTTON = By.xpath("//input[@type='submit' and @value='Add Workout']");

    public void open() {
        driver.get("https://log.finalsurge.com/WorkoutAdd.cshtml");
    }

    public void clickAddWorkout(String type) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By workoutType = By.xpath(String.format(WORKOUT_ADD, type));
        wait.until(ExpectedConditions.elementToBeClickable(workoutType)).click();
    }

    public void createRunWorkout(
            String type,
            String date,
            String time,
            String name,
            String description,
            String distance,
            String unit,
            String duration,
            boolean checked,
            String place,
            String age,
            String mood,
            String effort,
            String minRate,
            String avgRate,
            String maxRate,
            String calories) {

        clickAddWorkout(type);
        new DatePicker(driver, "Date").setDate(date);
        new TimePicker(driver, "Time of Day").setTime(time);
        new Input(driver, "Workout Name").write(name); //название тренировки
        new TextArea(driver, "Workout Description").write(description); //описание тренировки
        new Input(driver, "Distance").write(distance); //дистанция число
        new Dropdown(driver, "Distance").select(unit); //дистанция тип
        new Input(driver, "Duration").write(duration); //продолжительность тренировки
        new Checkbox(driver, "Mark as Race").set(checked);
        if (checked) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.attributeContains(By.id("IsRaceForm"), "class", "in"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("OverallPlace")));
        }
        new Input(driver, "Overall Place").write(place);
        new Input(driver, "Age Group Place").write(age);
        new RadioButton(driver, "How I Felt").select(mood);
        new Dropdown(driver, "Perceived Effort").select(effort); //тяжесть тренировки
        new Input(driver, "Min HR").write(minRate); //пульс
        new Input(driver, "Avg HR").write(avgRate);
        new Input(driver, "Max HR").write(maxRate);
        new Input(driver, "Calories Burned").write(calories);
        driver.findElement(SAVE_BUTTON).click();
    }

    public void createStrengthWorkout(
            String date,
            String time,
            String name,
            String description,
            String duration,
            String mood,
            String effort) {

        clickAddWorkout("Strength Training");
        new DatePicker(driver, "Date").setDate(date);
        new TimePicker(driver, "Time of Day").setTime(time);
        new Input(driver, "Workout Name").write(name);
        new TextArea(driver, "Workout Description").write(description);
        new Input(driver, "Duration").write(duration);
        new RadioButton(driver, "How I Felt").select(mood);
        new Dropdown(driver, "Perceived Effort").select(effort);
        driver.findElement(SAVE_BUTTON).click();
    }
}