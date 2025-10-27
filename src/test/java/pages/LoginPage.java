package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import wrappers.Input;

public class LoginPage extends BasePage {

    public LoginPage (WebDriver driver) {
        super(driver);
    }

    private final By LOGIN_BUTTON = By.cssSelector("[type='submit']");

    @Step("Открытие страницы Login Page")
    public void open() {
        driver.get("https://log.finalsurge.com/Login.cshtml");
    }

    @Step("Вход на сайт с именем пользователя: {email} и паролем: {password}")
    public void login(String email, String password) {
        new Input(driver, "Email").write(email);
        new Input(driver, "Password").write(password);
        driver.findElement(LOGIN_BUTTON).click();
    }
}