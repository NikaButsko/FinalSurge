package pages;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import wrappers.Input;

@Log4j2
public class LoginPage extends BasePage {

    public LoginPage (WebDriver driver) {
        super(driver);
    }

    private final By LOGIN_BUTTON = By.cssSelector("[type='submit']");

    @Step("Opening the Login Page")
    public LoginPage open() {
        log.info("Opening Login Page");
        driver.get(BASE_URL);
        return this;
    }

    @Step("Login to the site with username: {email} and password: {password}")
    public CalendarPage login(String email, String password) {
        log.info("Log in using creds {} and {}", email, password);
        new Input(driver, "Email").write(email);
        new Input(driver, "Password").write(password);
        driver.findElement(LOGIN_BUTTON).click();
        return new CalendarPage(driver);
    }
}