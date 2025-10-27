package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Checkbox {

    WebDriver driver;
    String label;

    private final String BASE_CHECKBOX = "//label[.//span[normalize-space(text())='%s']]//input[@type='checkbox']";

    public Checkbox(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void set(boolean checked) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By by = By.xpath(String.format(BASE_CHECKBOX, label));
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(by));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
        if (checkbox.isSelected() != checked) {
            checkbox.click();
        }
    }
}