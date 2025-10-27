package wrappers;

import org.openqa.selenium.*;

public class Input {

    WebDriver driver;
    String label;

    private final String BASE_INPUT =
            "//label[normalize-space(text())='%s']/following-sibling::input | " +
                    "//input[@id=//label[normalize-space(text())='%s']/@for]";

    public Input(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        if (text == null || text.isBlank()) return;
        var elements = driver.findElements(By.xpath(String.format(BASE_INPUT, label, label)));
        for (WebElement el : elements) {
            if (el.isDisplayed()) {
                el.clear();
                el.sendKeys(text);
                return;
            }
        }
        throw new NoSuchElementException("No visible input found for label: " + label);
    }
}