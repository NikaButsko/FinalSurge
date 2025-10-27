package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextArea {

    WebDriver driver;
    String label;

    private final String BASE_TEXTAREA = "//label[text()='%s']/following::textarea[1]";

    public TextArea(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        if (text == null || text.isBlank()) return;
        By search = By.xpath(String.format(BASE_TEXTAREA, label));
        WebElement element = driver.findElement(search);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        element.sendKeys(text);
    }
}