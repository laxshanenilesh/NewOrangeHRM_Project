package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
	
    WebDriver driver;
    WebDriverWait wait;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(xpath = "(//a[contains(@href,'Admin')])") private WebElement adminTab;
    @FindBy(xpath = "//h5[text()='System Users']") private WebElement adminPageTitle;
    @FindBy(xpath = "//button[text()=' Add ']") private WebElement addButton;
    @FindBy(xpath = "//h6[text()='Add User']") private WebElement addUserTitle;

    @FindBy(xpath = "(//input[contains(@class,'oxd-input oxd-input--active')])[2]") private WebElement usernameField;
    @FindBy(xpath = "//input[@type='password']") private WebElement passwordField;
    @FindBy(xpath = "//button[normalize-space()='Save']") private WebElement saveButton;
    @FindBy(xpath = "//div[contains(text(),'Success')]") private WebElement successMsg;

    @FindBy(xpath = "//input[@placeholder='Search']") private WebElement searchBox;
    @FindBy(xpath = "//button[normalize-space()='Search']") private WebElement searchBtn;
    @FindBy(xpath = "//div[@role='row']") private WebElement searchRow;

    @FindBy(xpath = "//button[normalize-space()='Delete']") private WebElement deleteBtn;
    @FindBy(xpath = "//button[normalize-space()='Yes, Delete']") private WebElement confirmDeleteBtn;
    @FindBy(xpath = "//h5[text()='System Users']") private WebElement SystemUser;


    public void clickAdminTab() {
        wait.until(ExpectedConditions.elementToBeClickable(adminTab)).click();
    }

    public boolean isAdminPageOpened() {
        return wait.until(ExpectedConditions.visibilityOf(adminPageTitle)).isDisplayed();
    }

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public boolean isAddUserFormVisible() {
        return wait.until(ExpectedConditions.visibilityOf(addUserTitle)).isDisplayed();
    }

    // ✅ TC_Admin_003: Create new user
    public void fillUserDetailsAndSave() {
        String newUser = "demoUser" + System.currentTimeMillis();
        wait.until(ExpectedConditions.visibilityOf(usernameField)).sendKeys(newUser);
        wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys("Demo@123");
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean isUserCreated() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(successMsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ TC_Admin_004: Search user
    public void searchUser(String username) {
        wait.until(ExpectedConditions.visibilityOf(searchBox)).clear();
        searchBox.sendKeys(username);
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
    }

    public boolean isUserFound() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(searchRow)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ TC_Admin_005: Delete user
    public void deleteUser(String username) {
        try {
            searchUser(username);
            WebElement checkbox = driver.findElement(By.xpath("//div[@role='row']//input[@type='checkbox']"));
            wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
            wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
            wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteBtn)).click();
        } catch (Exception e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
        
        public boolean isSystemUsersPageVisible() {
        	try {
                return wait.until(ExpectedConditions.visibilityOf(SystemUser)).isDisplayed();
            } catch (Exception e) {
                return false;
            } 
        }
        	
        	}
    
