package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

@Log4j2
public class DatePicker {

    private final WebDriver driver;
    private final String label;

    private static final String DATE_LOCATOR = "//div[label[text()='%s']]//input[@type='date' or contains(@id,'Date')]";

    public DatePicker(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void setDate (String date) {
        log.info("Setting date {} for {}", date, label);
        if (date == null || date.isBlank()) return;
        WebElement dateField = driver.findElement(By.xpath(String.format(DATE_LOCATOR, label)));
        dateField.clear();
        dateField.sendKeys(date);
    }
}