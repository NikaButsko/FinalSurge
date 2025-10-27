package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void checkLogIntoAccount() {
        loginPage.open();
        loginPage.login("hikkymeow69@gmail.com", "!VeBu!2222");
        Assert.assertTrue(calendarPage.isCalendarVisible(), "Календарь не отображен!");
    }
}