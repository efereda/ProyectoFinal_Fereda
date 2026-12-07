package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class PIMPage extends BasePage {


    private By employeeNameInput = By.xpath("//div[label[text()='Employee Name']]/following-sibling::div//input");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By tableRows = By.xpath("//div[@class='oxd-table-card']");
    private By noRecordsMessage = By.xpath("//span[text()='No Records Found']");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    public PIMPage searchEmployeeByName(String name) {
        type(employeeNameInput, name);
        click(searchBtn);
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        return this;
    }

    public boolean hasResults() {
        List<WebElement> results = driver.findElements(tableRows);
        return !results.isEmpty();
    }

    public boolean isNoRecordsDisplayed() {
        return isElementVisible(noRecordsMessage);
    }

    public boolean isOnPIMPage() {
        return waitForUrlContains("pim/viewEmployeeList");
    }
}