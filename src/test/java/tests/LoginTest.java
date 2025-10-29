package tests;

import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    @Description("Login with positive value")
    public void checkLogIntoAccount() {
        loginPage.open()
        .login("hikkymeow69@gmail.com", "!VeBu!2222");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Календарь не отображен!");
    }
}