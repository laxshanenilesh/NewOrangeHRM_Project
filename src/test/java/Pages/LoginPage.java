package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BasePackage.MainClass;

public class LoginPage extends MainClass {
	
	  WebDriverWait wait;
		
    @FindBy(xpath="//input[@name='username']") private WebElement UserName;
    @FindBy(xpath="//input[@type='password']") private WebElement Pass;
    @FindBy(xpath="//button[@type='submit']") private WebElement Login;	
    @FindBy(xpath="//p[text()='Invalid credentials']") private WebElement InvalidCredential;
    @FindBy(xpath="//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")private WebElement Required; 

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
       this. wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void enterUsername(String uname) {
    	wait.until(ExpectedConditions.visibilityOf(UserName));
       wait.until(ExpectedConditions.elementToBeClickable(UserName));
        UserName.clear();
        UserName.sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOf(Pass));
        Pass.clear();
        Pass.sendKeys(pwd);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(Login));
        Login.click();
    }

    public String loginToHRM(String uname, String pwd) {
        enterUsername(uname);
        enterPassword(pwd);
        clickLogin();
        return driver.getCurrentUrl();
    }
    

	public String getLoginErrorMessage() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOf(InvalidCredential)).getText();
	    } catch (Exception e) {
	        try {
	            return wait.until(ExpectedConditions.visibilityOf(Required)).getText();
	        } catch (Exception ex) {
	            return "Error message not found";
	        }
	    }
	}
    
    public String loginAndGetError(String uname, String pwd) {
        enterUsername(uname);
        enterPassword(pwd);
        clickLogin();

        try 
        {
            return wait.until(ExpectedConditions.visibilityOf(InvalidCredential)).getText();
        } 
        
        catch (Exception e) 
        
        {
            try 
            {
                return wait.until(ExpectedConditions.visibilityOf(Required)).getText();
            } 
            
            catch (Exception ex) {
                return "Error message not found";
         }
       }
    }
} 