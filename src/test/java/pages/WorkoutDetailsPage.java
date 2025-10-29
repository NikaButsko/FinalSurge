package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WorkoutDetailsPage extends BasePage {

    private final By WORKOUT_DETAILS_HEADER = By.xpath("//h4[normalize-space()='Workout Details']");
    private final By WORKOUT_TYPE = By.cssSelector(".activityTypeName");
    private final By WORKOUT_NAME = By.xpath("//span[@class='activityTypeName']/following::div[normalize-space()][1]");


    public WorkoutDetailsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Opening the Workout Details page")
    public WorkoutDetailsPage isPageOpened() {
        wait.until(ExpectedConditions.urlContains("WorkoutDetails"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(WORKOUT_DETAILS_HEADER));
        wait.until(ExpectedConditions.visibilityOfElementLocated(WORKOUT_TYPE));
        wait.until(ExpectedConditions.visibilityOfElementLocated(WORKOUT_NAME));
        return this;
    }

    @Step("Get name of specific workout")
    public String getNameOfWorkout() {
        return driver.findElement(WORKOUT_NAME).getText().trim();
    }
}