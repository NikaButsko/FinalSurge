package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DatePicker {

    WebDriver driver;
    String label;

    private final String DATE_LOCATOR = "//div[label[text()='%s']]//input[@type='date' or contains(@id,'Date')]";

    public DatePicker(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void setDate (String date) {
        if (date == null || date.isBlank()) return;
        WebElement dateField = driver.findElement(By.xpath(String.format(DATE_LOCATOR, label)));
        dateField.clear();
        dateField.sendKeys(date);
    }
}