package wrappers;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Dropdown {

    WebDriver driver;
    String label;
    WebDriverWait wait;

    private final String BASE_SELECT =
            "//label[normalize-space(text())='%s']/following-sibling::select | " +
                    "//select[@id=//label[normalize-space(text())='%s']/@for]";

    public Dropdown(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void select(String option) {
        By locator = By.xpath(String.format(BASE_SELECT, label, label));
        var selects = driver.findElements(locator);
        for (WebElement el : selects) {
            if (el.isDisplayed()) {
                new Select(el).selectByVisibleText(option);
                return;
            }
        }
        throw new NoSuchElementException("No visible dropdown found for label: " + label);
    }
}