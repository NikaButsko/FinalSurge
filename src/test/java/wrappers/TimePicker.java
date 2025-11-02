package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class TimePicker {

    private final WebDriver driver;
    private final String label;

    private static final String TIME_LOCATOR = "//div[label[text()='%s']]//input[@type='time' or contains(@id,'Time')]";

    public TimePicker(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void setTime (String time) {
        log.info("Setting time {} for {}", time, label);
        if (time == null || time.isBlank()) return;
        driver.findElement(By.xpath(String.format(TIME_LOCATOR, label))).sendKeys(time);
    }
}