package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginBtn = By.xpath("//button[@type='submit']");
    private By errorMsg = By.xpath("//p[contains(@class, 'oxd-alert-content-text')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goTo() {
        driver.get(URL);
        return this;
    }

    public LoginPage enterUserName(String user) {
        type(usernameField, user);
        return this;
    }

    public LoginPage enterPassword(String pass) {
        type(passwordField, pass);
        return this;
    }

    public DashboardPage clickLogin() {
        click(loginBtn);
        return new DashboardPage(driver);
    }

    public DashboardPage loginAs(String user, String pass) {
        enterUserName(user);
        enterPassword(pass);
        return clickLogin();
    }

    public boolean isOnLoginPage() {
        return isElementVisible(loginBtn);
    }

    public boolean isErrorDisplayed() {
        return isElementVisible(errorMsg);
    }
}