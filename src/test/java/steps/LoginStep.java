package steps;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

@Log4j2
public class LoginStep {

    LoginPage loginPage;

    public LoginStep(WebDriver driver) {
        loginPage = new LoginPage(driver);
    }

    @Step("Logging via credentials: {email} and {password}")
    public void login(String user, String password) {
        log.info("[STEP] Login as {} and {}", user, password);
        loginPage.open()
                .login(user, password);
        log.info("[STEP] Login submitted for {} and {}", user, password);
    }
}