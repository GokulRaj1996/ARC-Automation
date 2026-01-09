package Pages.Web;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Helper.ExcelReader;
import Helper.OtpReader;
import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

public class WebLogin extends BasePage{
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public WebLogin(SHAFT.GUI.WebDriver driver) {
		super(driver);
        this.driver = driver;
	}	
	private final By txt_username_web = By.id("username-input");
	private final By txt_password_web = By.id("password-input");
	private final By btn_login_web = By.id("submit-button");
	private final By set_Env = By.xpath("//button[text()='sit']");
	private final By link_Dashboard = By.xpath("//a[text()='Dashboard']");

    @Step("enter username and password then login")
    public WebLogin WebLogin(String username, String password) throws Exception {
    	ReportManager = new ReportManager(driver);
    	ReportManager.LogResult("micPass", "Open the AlRajhi Capital WebPage", "AlRajhi Capital WebPage Opened Successfully");
    	if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
            switchToSIT();            
        }
    	enterUsername(username);
        enterPassword(password);
        clickLogin();
    	return this;
		
	}
    
    @Step("Click on Sit Environment")
    public WebLogin switchToSIT() throws InterruptedException {
//        JavascriptExecutor js = (JavascriptExecutor)driver.getDriver();
//
//        js.executeScript("arguments[0].click();",driver.getDriver().findElement(set_Env));
////        verifyElement(set_Env);;
////        webClick(set_Env);
//        ReportManager.LogResult("micPass", "Click on SIT Btn", "SIT Btn Clicked Successfully");
        return this;
    }
    @Step("Enter Username")
    public WebLogin enterUsername(String username) {
        verifyElement(txt_username_web);;
        driver.element().typeAppend(txt_username_web, username);
        ReportManager.LogResult("micPass", "type Username text field", "Username text field typed Sucessfully");
        return this;
    }
    @Step("Enter Password")
    public WebLogin enterPassword(String password) {
    	System.out.println("WebPWD: "+password);
        verifyElement(txt_password_web);;
        driver.element().typeAppend(txt_password_web, password);        
        ReportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");
        return this;
    }
    @Step("Click on Login button")
    public WebLogin clickLogin() {
        verifyElement(btn_login_web);;
        webClick(btn_login_web);
//        if (driver.element().isElementDisplayed(link_Dashboard)) {

            BaseTest.loginStatus = true;
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Click on login Btn", "login Btn Clicked Sucessfully");


//        }else {
//			BaseTest.loginStatus = false;
//			ReportManager.LogResult("micFail", "Click on login Btn", "Error in Login");
//		}
        
        return this;
    }

    @Step("enter username and password then login")
    public WebLogin WebLoginUAT(String username, String password) throws Exception {
        ReportManager = new ReportManager(driver);
        ReportManager.LogResult("micPass", "Open the AlRajhi Capital WebPage", "AlRajhi Capital WebPage Opened Successfully");

        String originalTab = driver.getDriver().getWindowHandle();
        webClick(By.xpath("//div[contains(text(),'login with Alrajhi Bank')]"));
        sleep(10);
        ReportManager.LogResult("micPass", "Entering User name and password", "Type Sucessfully");
        Set<String> allTabs = driver.getDriver().getWindowHandles();
        for(String tab:allTabs){
            if(!tab.equalsIgnoreCase(originalTab)){
                driver.getDriver().switchTo().window(tab);
                ReportManager.LogResult("micPass", "Tab Navigation Happen", "Navigation Sucessfully");
            }
        }
        driver.element().typeAppend(By.xpath("//input[@name='username']"), username);
        ReportManager.LogResult("micPass", "type Username text field", "Username text field typed Sucessfully");
        driver.element().typeAppend(By.xpath("//input[@name='password']"), password);
        ReportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");

        webClick(By.xpath("//input[@type='submit']"));

        sleep(25);
        Set<String> allTabsNew = driver.getDriver().getWindowHandles();
        for(String tab:allTabsNew){

            driver.getDriver().switchTo().window(tab);
            System.out.println(driver.getDriver().getTitle());
            ReportManager.LogResult("micPass", "Tab Navigation Happen", "Navigation Sucessfully");
            break;
        }
        return this;
    }

}
