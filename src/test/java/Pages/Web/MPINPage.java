package Pages.Web;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.List;

public class MPINPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;
    public MPINPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By inp_MPIN = By.xpath("//*[text()='Enter the 5-digit MPIN']/following-sibling::div//input");
    private final By inp_confirmMPIN = By.xpath("//*[text()='Confirm the MPIN']/following-sibling::div//input");
    private final By lbl_FiveDigitsMPIN = By.xpath("//*[text()='Enter the 5-digit MPIN']");
    private final By lbl_confirmTheMPIN = By.xpath("//*[text()='Confirm the MPIN']");
    private final By mpinErrorMessage = By.xpath("//div[@class='flex items-center gap-3']/p[@class='text-text-red text-xs bg-transparent']");
    private final By btn_setMPIN = By.xpath("//button[text()='Set MPIN']");
    private final By btn_confirmMPIN = By.xpath("//button[text()='Confirm the MPIN']");
    private final By lnk_dashboard = By.xpath("//a[text()='Dashboard']");
    private final By lbl_welcomeUsername = By.xpath("//*[contains(text(),'Welcome back,')]/following-sibling::div/p");


    @Step("Enter MPIN")
    public MPINPage enterMPIN(String MPIN) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_MPIN);;
        webClick(inp_MPIN);
        try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

//        driver.element().clear(inp_MPIN);
        driver.element().type(inp_MPIN,MPIN);
//        webClick(lbl_FiveDigitsMPIN);
        ReportManager.LogResult("micPass", "enter MPIN", "enter Successfully");
        return this;
    }

    @Step("Enter Confirm MPIN")
    public MPINPage enterConfirmMPIN(String MPIN) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_confirmMPIN);;
        webClick(inp_confirmMPIN);

        try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(2000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        driver.element().type(inp_confirmMPIN,MPIN);
//        webClick(lbl_confirmTheMPIN);
        ReportManager.LogResult("micPass", "enter confirm MPIN", "enter Successfully");
        return this;
    }

    @Step("Verify MPIN Error Message")
    public MPINPage verifyMPINErrorMessage(String errorMessage) {
        ReportManager = new ReportManager(driver);
        verifyElement(mpinErrorMessage);;
        List<WebElement> errorElements=driver.getDriver().findElements(mpinErrorMessage);
        for(WebElement errorElement : errorElements){
            if(errorElement.getText().equals(errorMessage)){
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Verify MPIN Error Message", "verify Successfully");
break;
            }
        }
        ReportManager.LogResult("micFail", "Verify MPIN Error Message", "Not verified Successfully");
        return this;
    }

    @Step("Set MPIN")
    public MPINPage clickOnSetMPIN() {
        ReportManager = new ReportManager(driver);
        verifyElement(btn_setMPIN);;
        webClick(btn_setMPIN);

        ReportManager.LogResult("micPass", "set MPIN", "click Successfully");
        return this;
    }

    @Step("Click on confirm the MPIN")
    public MPINPage clickOnConfirmMPIN() {
        ReportManager = new ReportManager(driver);
        verifyElement(btn_confirmMPIN);;
        webClick(btn_confirmMPIN);
        ReportManager.LogResult("micPass", "confirm the MPIN", "click Successfully");
        return this;
    }

    @Step("Verify Dashboard Page")
    public MPINPage verifyDashboardPage() {
        ReportManager = new ReportManager(driver);
        verifyElement(lnk_dashboard);;
       if(driver.getDriver().findElement(lnk_dashboard).isDisplayed()){
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Verify Dashboard Page", "verify Successfully");

        }
        ReportManager.LogResult("micFail", "Verify Dashboard Page", "Not verified Successfully");
        return this;
    }

    @Step("Verify Welcome username MPIN")
    public MPINPage verifyWelcomeUsernameOnMPIN(String username) {
        ReportManager = new ReportManager(driver);
        try{
            verifyElement(lbl_welcomeUsername);;
            if(driver.element().getText(lbl_welcomeUsername).equalsIgnoreCase(username)){
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Verify Welcome username MPIN", "verify Successfully");
            }else{
                ReportManager.LogResult("micPFail", "Verify Welcome username MPIN", "not verify Successfully");
            }
        }catch (Exception e){
            ReportManager.LogResult("micPFail", "Verify Welcome username MPIN", "not verify Successfully");

        }

         return this;
    }








}
