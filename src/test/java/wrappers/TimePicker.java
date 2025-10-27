package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TimePicker {

    WebDriver driver;
    String label;

    private final String TIME_LOCATOR = "//div[label[text()='%s']]//input[@type='time' or contains(@id,'Time')]";

    public TimePicker(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void setTime (String time) {
        if (time == null || time.isBlank()) return;
        driver.findElement(By.xpath(String.format(TIME_LOCATOR, label))).sendKeys(time);
    }
}