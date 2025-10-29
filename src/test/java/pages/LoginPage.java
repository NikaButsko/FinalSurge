package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.Input;

public class LoginPage extends BasePage {

    public LoginPage (WebDriver driver) {
        super(driver);
    }

    private final By LOGIN_BUTTON = By.cssSelector("[type='submit']");

    @Step("Opening the Login Page")
    public LoginPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Login Page is opened")
    public LoginPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
        return this;
    }
    @Step("Login to the site with username: {email} and password: {password}")
    public CalendarPage login(String email, String password) {
        new Input(driver, "Email").write(email);
        new Input(driver, "Password").write(password);
        driver.findElement(LOGIN_BUTTON).click();
        return new CalendarPage(driver);
    }
}