package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private By pimModule = By.xpath("//span[text()='PIM']/parent::a");
    private By userDropdown = By.className("oxd-userdropdown-tab");


    private By logoutLink = By.xpath("//a[contains(@href, 'logout') or text()='Logout']");

    private By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public PIMPage goToPIM() {
        click(pimModule);
        return new PIMPage(driver);
    }

    public LoginPage logout() {
        click(userDropdown);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        click(logoutLink);
        return new LoginPage(driver);
    }

    public boolean isOnDashboard() {
        return waitForUrlContains("dashboard");
    }

    public String getHeaderText() {
        return getText(dashboardHeader);
    }
}