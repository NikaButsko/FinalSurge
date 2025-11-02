package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

@Log4j2
public class TextArea {

    private final WebDriver driver;
    private final String label;

    private static final String BASE_TEXTAREA = "//label[text()='%s']/following::textarea[1]";

    public TextArea(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        log.info("Writing text into textarea {}", label);
        if (text == null || text.isBlank()) return;
        By search = By.xpath(String.format(BASE_TEXTAREA, label));
        WebElement element = driver.findElement(search);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        element.sendKeys(text);
    }
}