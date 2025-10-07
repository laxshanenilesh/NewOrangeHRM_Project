package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
  
	 WebDriver driver;

	 @FindBy(xpath = "//a[contains(@href, 'dashboard')]") private WebElement dashboardTitle;
	 @FindBy(xpath = "//span[text()='Admin']") private WebElement sidebarAdmin;
	 @FindBy(xpath = "//span[text()='PIM']") private WebElement sidebarPIM;
	 @FindBy(xpath = "//span[text()='Leave']") private WebElement sidebarLeave;
	 @FindBy(xpath = "//p[text()='Time at Work']") private WebElement widgetTimeAtWork;
	 @FindBy(xpath = "//p[text()='My Actions']") private WebElement widgetMyActions;
	 @FindBy(xpath = "//p[text()='Quick Launch']") private WebElement widgetQuickLaunch;
	 @FindBy(xpath = "//p[text()='Buzz Latest Posts']") private WebElement widgetBuzzPosts;
	 @FindBy(xpath = "//div[@class='oxd-layout-footer']") private WebElement footer;
	 
	 
	    public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this); // initialize @FindBy elements
	    }

	     // ========== METHODS TO VERIFY ==========
	    public boolean isDashboardDisplayed() {
	        return dashboardTitle.isDisplayed();
	    }

	    public boolean isSidebarItemVisible() {
	        return sidebarAdmin.isDisplayed()
	            && sidebarPIM.isDisplayed()
	            && sidebarLeave.isDisplayed();
	    }

	    public boolean areWidgetsVisible() {
	        return widgetTimeAtWork.isDisplayed()
	            && widgetMyActions.isDisplayed()
	            && widgetQuickLaunch.isDisplayed()
	            && widgetBuzzPosts.isDisplayed();
	    }

	    public boolean isFooterVisible() {
	        return footer.isDisplayed();
	    }
	}

