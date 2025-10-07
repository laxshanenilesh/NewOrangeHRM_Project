package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import BasePackage.MainClass;

public class AdminUserManagementPage extends MainClass {
	
	WebDriver driver;
    WebDriverWait wait;

    public AdminUserManagementPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//a[contains(@href,'Admin')])") private WebElement adminTab;
    @FindBy(xpath = "//button[text()=' Add ']") private WebElement addButton;
    @FindBy(xpath = "//input[@placeholder='Username']") private WebElement usernameField;
    @FindBy(xpath = "//input[@placeholder='Type for hints...']") private WebElement empNameField;
    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[1]") private WebElement userRoleDropdown;
    @FindBy(xpath = "//div[@role='option']//span") private List<WebElement> userRoleOptions;
    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]") private WebElement statusDropdown;
    @FindBy(xpath = "//div[@role='option']//span") private List<WebElement> statusOptions;
    @FindBy(xpath = "//input[@type='password']") private WebElement passwordField;
    @FindBy(xpath = "(//input[@type='password'])[2]") private WebElement confirmPasswordField;
    @FindBy(xpath = "//button[text()=' Save ']") private WebElement saveButton;

    public void clickAdminTab() {
        wait.until(ExpectedConditions.elementToBeClickable(adminTab)).click();
    }

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public boolean isAddUserFormVisible() {
        return wait.until(ExpectedConditions.visibilityOf(usernameField)).isDisplayed();
    }

    public void fillUserForm(String username, String empName, String role, String status, String password, String pass, String expresult, String testresult) {
        usernameField.sendKeys(username);
        empNameField.sendKeys(empName);

        userRoleDropdown.click();
        selectOptionByText(userRoleOptions, role);

        statusDropdown.click();
        selectOptionByText(statusOptions, status);

        passwordField.sendKeys(password);
        confirmPasswordField.sendKeys(password);
    }

    private void selectOptionByText(List<WebElement> options, String text) {
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(text)) {
                option.click();
                break;
            }
        }
    }

    public void clickSave() {
        saveButton.click();
    }

    public boolean isUserCreated() {
        try {
            WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'oxd-toast-content')]")));
            return toast.getText().toLowerCase().contains("success");
        } catch (Exception e) {
            return false;
        }
    }
}
