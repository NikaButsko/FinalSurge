package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.*;

@Log4j2
public class Input {

    private final WebDriver driver;
    private final String label;

    private static final String BASE_INPUT =
            "//label[normalize-space(text())='%s']/following-sibling::input | " +
                    "//input[@id=//label[normalize-space(text())='%s']/@for]";

    public Input(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        log.info("Writing {} into {}", text, label);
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