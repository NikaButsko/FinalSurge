package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPageFactory extends BasePage {

    @FindBy(id = "login_name")
    WebElement userNameField;
    @FindBy(id = "login_password")
    WebElement passwordField;
    @FindBy(xpath = "//button[text()='Login']")
    WebElement loginButton;

    public LoginPageFactory(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void open() { driver.get(BASE_URL); }

    public void isPageOpened() { wait.until(ExpectedConditions.visibilityOf(userNameField)); }

    public void login(String user, String password) {
        userNameField.sendKeys(user);
        passwordField.sendKeys(password);
        loginButton.click();
    }
}