package pages;

import dto.BikeWorkout;
import dto.CrossWorkout;
import dto.RunWorkout;
import dto.StrengthWorkout;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

@Log4j2
public class WorkoutPage extends BasePage {

    public WorkoutPage(WebDriver driver) {
        super(driver);
    }

    private final String WORKOUT_ADD = "//a[contains(@class,'typeselector') and normalize-space(.)='%s']";
    private final By SAVE_BUTTON = By.xpath("//input[@type='submit' and @value='Add Workout']");
    private final By RACE_FORM = By.id("IsRaceForm");
    private final By OVERALL_PLACE = By.id("OverallPlace");
    private final By WORKOUT_DETAILS_HEADER = By.xpath("//h4[normalize-space()='Workout Details']");

    public WorkoutPage open() {
        log.info("Opening Workout creation page");
        driver.get("https://log.finalsurge.com/WorkoutAdd.cshtml");
        return this;
    }

    @Step("Select workout type: {type}")
    public WorkoutPage clickAddWorkout(String type) {
        log.info("Selecting workout type: {}", type);
        By workoutType = By.xpath(String.format(WORKOUT_ADD, type));
        wait.until(ExpectedConditions.elementToBeClickable(workoutType)).click();
        return this;
    }

    @Step("Save workout and wait for Details page")
    private WorkoutDetailsPage clickSaveAndWaitDetails() {
        log.info("Saving workout and waiting for details page...");
        driver.findElement(SAVE_BUTTON).click();
        wait.until(ExpectedConditions.urlContains("WorkoutDetails"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(WORKOUT_DETAILS_HEADER));
        return new WorkoutDetailsPage(driver);
    }

    @Step("Create run workout")
    public WorkoutDetailsPage createRunWorkout(RunWorkout workout) {
        clickAddWorkout("Run");
        new DatePicker(driver, "Date").setDate(workout.getDate());
        new TimePicker(driver, "Time of Day").setTime(workout.getTime());
        new Input(driver, "Workout Name").write(workout.getName()); //название тренировки
        new TextArea(driver, "Workout Description").write(workout.getDescription()); //описание тренировки
        new Input(driver, "Distance").write(workout.getDistance()); //дистанция число
        new Dropdown(driver, "Distance").select(workout.getUnit()); //дистанция тип
        new Input(driver, "Duration").write(workout.getDuration()); //продолжительность тренировки
        new Checkbox(driver, "Mark as Race").set(workout.isChecked());
        if (workout.isChecked()) {
            wait.until(ExpectedConditions.attributeContains(RACE_FORM, "class", "in"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(OVERALL_PLACE));
            new Input(driver, "Overall Place").write(workout.getPlace());
            new Input(driver, "Age Group Place").write(workout.getAge());
        }
        new RadioButton(driver, "How I Felt").select(workout.getMood());
        new Dropdown(driver, "Perceived Effort").select(workout.getEffort()); //тяжесть тренировки
        new Input(driver, "Min HR").write(workout.getMinRate()); //пульс
        new Input(driver, "Avg HR").write(workout.getAvgRate());
        new Input(driver, "Max HR").write(workout.getMaxRate());
        new Input(driver, "Calories Burned").write(workout.getCalories());
        return clickSaveAndWaitDetails();
    }

    @Step("Create strength workout")
    public WorkoutDetailsPage createStrengthWorkout(StrengthWorkout workout) {
        clickAddWorkout("Strength Training");
        new DatePicker(driver, "Date").setDate(workout.getDate());
        new TimePicker(driver, "Time of Day").setTime(workout.getTime());
        new Input(driver, "Workout Name").write(workout.getName());
        new TextArea(driver, "Workout Description").write(workout.getDescription());
        new Input(driver, "Duration").write(workout.getDuration());
        new RadioButton(driver, "How I Felt").select(workout.getMood());
        new Dropdown(driver, "Perceived Effort").select(workout.getEffort());
        return clickSaveAndWaitDetails();
    }

    @Step("Create cross workout")
    public WorkoutDetailsPage createCrossWorkout(CrossWorkout workout) {
        clickAddWorkout("Cross Training");
        new DatePicker(driver, "Date").setDate(workout.getDate());
        new TimePicker(driver, "Time of Day").setTime(workout.getTime());
        new Input(driver, "Workout Name").write(workout.getName()); //название тренировки
        new TextArea(driver, "Workout Description").write(workout.getDescription()); //описание тренировки
        new Input(driver, "Distance").write(workout.getDistance()); //дистанция число
        new Dropdown(driver, "Distance").select(workout.getUnit()); //дистанция тип
        new Input(driver, "Duration").write(workout.getDuration()); //продолжительность тренировки
        new Checkbox(driver, "Mark as Race").set(workout.isChecked());
        if (workout.isChecked()) {
            wait.until(ExpectedConditions.attributeContains(RACE_FORM, "class", "in"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(OVERALL_PLACE));
            new Input(driver, "Overall Place").write(workout.getPlace());
            new Input(driver, "Age Group Place").write(workout.getAge());
        }
        new RadioButton(driver, "How I Felt").select(workout.getMood());
        new Dropdown(driver, "Perceived Effort").select(workout.getEffort()); //тяжесть тренировки
        new Input(driver, "Min HR").write(workout.getMinRate()); //пульс
        new Input(driver, "Avg HR").write(workout.getAvgRate());
        new Input(driver, "Max HR").write(workout.getMaxRate());
        new Input(driver, "Calories Burned").write(workout.getCalories());
        return clickSaveAndWaitDetails();
    }

    @Step("Create bike workout")
    public WorkoutDetailsPage createBikeWorkout(BikeWorkout workout) {
        clickAddWorkout("Bike");
        new DatePicker(driver, "Date").setDate(workout.getDate());
        new TimePicker(driver, "Time of Day").setTime(workout.getTime());
        new Input(driver, "Workout Name").write(workout.getName()); //название тренировки
        new TextArea(driver, "Workout Description").write(workout.getDescription()); //описание тренировки
        new Input(driver, "Distance").write(workout.getDistance()); //дистанция число
        new Dropdown(driver, "Distance").select(workout.getUnit()); //дистанция тип
        new Input(driver, "Duration").write(workout.getDuration()); //продолжительность тренировки
        new Input(driver, "Elevation Gain").write(workout.getGain()); //набор высоты
        new Dropdown(driver, "Elevation Gain").select(workout.getGainUnit());
        new Input(driver, "Elevation Loss").write(workout.getLoss()); //потеря высоты
        new Dropdown(driver, "Elevation Loss").select(workout.getLossUnit());
        new Checkbox(driver, "Mark as Race").set(workout.isChecked());
        if (workout.isChecked()) {
            wait.until(ExpectedConditions.attributeContains(RACE_FORM, "class", "in"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(OVERALL_PLACE));
            new Input(driver, "Overall Place").write(workout.getPlace());
            new Input(driver, "Age Group Place").write(workout.getAge());
        }
        new RadioButton(driver, "How I Felt").select(workout.getMood());
        new Dropdown(driver, "Perceived Effort").select(workout.getEffort());//тяжесть тренировки
        new Input(driver, "Avg Power").write(workout.getAvgPower());
        new Input(driver, "Max Power").write(workout.getMaxPower());
        new Input(driver, "Avg Cadence").write(workout.getAvgCadence()); //средняя частота вращения педалей
        new Input(driver, "Max Cadence").write(workout.getMaxCadence());
        new Input(driver, "Min HR").write(workout.getMinRate()); //пульс
        new Input(driver, "Avg HR").write(workout.getAvgRate());
        new Input(driver, "Max HR").write(workout.getMaxRate());
        new Input(driver, "Calories Burned").write(workout.getCalories());
        return clickSaveAndWaitDetails();
    }
}