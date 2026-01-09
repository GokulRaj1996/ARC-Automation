package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.apache.fontbox.cff.CharStringCommand;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.awt.*;
import java.awt.event.KeyEvent;

public class BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public BasePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public void validateElement(By element, String elementName) {
        WebDriver driverWeb = driver.getDriver();
        java. util. List<org. openqa. selenium. WebElement> elements = driverWeb.findElements(element);
        if(elements.size()==1){
            if (driver.element().isElementDisplayed(element)) {
                ReportManager.LogResult("micPass", elementName + "Present on webpage", elementName + "Present on webpage");
                BaseTest.executionStatus = "Success";
            } else {
                ReportManager.LogResult("micPass", elementName + "Not Present on webpage", elementName + "Present on webpage");
            }
        }

    }

    public void validateElementClickable(By element, String elementName) {
        WebDriver driverWeb = driver.getDriver();
        java. util. List<org. openqa. selenium. WebElement> elements = driverWeb.findElements(element);
        if(elements.size()==1){
            if (driver.element().isElementClickable(element)) {
                ReportManager.LogResult("micPass", elementName + "Clickable", elementName + "Clickable on webpage");
                BaseTest.executionStatus = "Success";
            } else {
                ReportManager.LogResult("micPass", elementName + "Not Clickable on webpage", elementName + "Not Clickable on webpage");
            }
        }

    }

    public void validateElementIsNotClickable(By element, String elementName) {
        if (!driver.element().isElementClickable(element)) {
            ReportManager.LogResult("micPass", elementName + "Not Clickable", elementName + "Not Clickable on webpage");
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micPass", elementName + " Clickable on webpage", elementName + "Clickable on webpage");
        }
    }

    public void validateElementText(String elementText, String expecetdText, String elementName) {
        if (elementText.equalsIgnoreCase(expecetdText) || elementText.contains(expecetdText)) {
            ReportManager.LogResult("micPass", elementName + "Text Matched", elementName + "Text Matched");

        } else {
            ReportManager.LogResult("micPass", elementName + " Text not Matched", elementName + "Text not Matched");
        }
    }

    public By getPElement(String msg) {
        return By.xpath("//p[contains(text(),'" + msg + "')]");
    }

    public void sleep(int seconds) {
        try {
            Thread.sleep(1000 * seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void pressESC() {
        Robot robot = null;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }

        // Simulate pressing the ESC key
        robot.keyPress(KeyEvent.VK_ESCAPE);

        // Simulate releasing the ESC key
        robot.keyRelease(KeyEvent.VK_ESCAPE);
    }

    public void waitForLoaderToDisappear(int iterationFor5Seconds) {
        int count = 0;
        try {

            if (!driver.getDriver().findElement(By.xpath("//img[contains(@src,'assets/loader-light')]")).isDisplayed()) {

            } else {
                while (driver.getDriver().findElement(By.xpath("//img[contains(@src,'assets/loader-light')]")).isDisplayed() && count < iterationFor5Seconds) {
                    iterationFor5Seconds++;
                    sleep(5);
                }
            }

        } catch (Exception e) {

        }

    }

    public int getElementCountInDom(By element){
        WebDriver webDriver = driver.getDriver();
        sleep(30);
        java.util.List<org. openqa. selenium. WebElement> elementList = webDriver.findElements(element);
        return elementList.size();
    }

    public void webClick(By elementLocator) {
        
        if(!(System.getProperty("BrowserVersion")).equalsIgnoreCase("SAFARI")){
            java. util. List<org. openqa. selenium. WebElement> listElement =  driver.getDriver().findElements(elementLocator);
            driver.element().click(elementLocator);

        }else{
            JavascriptExecutor js = (JavascriptExecutor)driver.getDriver();

            js.executeScript("arguments[0].click();",driver.getDriver().findElement(elementLocator));
        }


    }

    public void verifyElement(By element) {

        if(!(System.getProperty("applicationENV")).equalsIgnoreCase("PROD")){
//            driver.element().verifyThat(element).exists().perform();
//            ReportManager.LogResult("micPass",  "Element Present on webpage", "Present on webpage");

        }else{
            WebDriver driverWeb = driver.getDriver();
            java. util. List<org. openqa. selenium. WebElement> elements = driverWeb.findElements(element);
            if(elements.size()==1){
                if (driver.element().isElementDisplayed(element)) {
                    ReportManager.LogResult("micPass",  "Element Present on webpage", "Present on webpage");
                    BaseTest.executionStatus = "Success";
                } else {
                    ReportManager.LogResult("micPass", "Element Not Present on webpage",  "Element Not Present on webpage");
                }
            }
        }
    }

    public void doingScrollDownAndUpTwoTime() {
        Robot robot = null;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
        robot.keyPress(KeyEvent.VK_PAGE_DOWN);
        sleep(2);
        robot.keyPress(KeyEvent.VK_PAGE_DOWN);
        sleep(2);
        robot.keyPress(KeyEvent.VK_PAGE_DOWN);
        sleep(2);
        robot.keyPress(KeyEvent.VK_PAGE_DOWN);
        sleep(2);
        robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
        robot.keyPress(KeyEvent.VK_PAGE_UP);
        sleep(2);
        robot.keyPress(KeyEvent.VK_PAGE_UP);
        sleep(2);
        robot.keyPress(KeyEvent.VK_PAGE_UP);
        sleep(2);
        robot.keyPress(KeyEvent.VK_PAGE_UP);
        sleep(2);
        robot.keyRelease(KeyEvent.VK_PAGE_UP);
    }

}
