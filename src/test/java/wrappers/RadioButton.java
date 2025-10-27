package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RadioButton {

    WebDriver driver;
    String label;

    private final String BASE_RADIOBUTTON = "//label[text()='%s']/following-sibling::div" +
            "[contains(@class,'ibutton-group')]//label[.//span[text()='%s']]";

    public RadioButton(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void select(String option) {
        if (option == null || option.isBlank()) return;
        WebElement element = driver.findElement(By.xpath(String.format(BASE_RADIOBUTTON, label, option)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element); //вместо клика на элемент
    }
}