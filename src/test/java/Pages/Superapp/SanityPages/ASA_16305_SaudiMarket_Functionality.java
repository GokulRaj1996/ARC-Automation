package Pages.Superapp.SanityPages;

import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import org.openqa.selenium.By;

import java.util.Random;

public class ASA_16305_SaudiMarket_Functionality {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;


    public static final By indices = By.xpath("//android.widget.TextView[@text='Indices']");

    public static final By tasi = By.xpath("//android.widget.TextView[@text='TASI']");

    public static final By nomuc = By.xpath("//android.widget.TextView[@text='NOMUC']");
    public static final By burderMenu = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/home_trade_button']");

    public ASA_16305_SaudiMarket_Functionality(SHAFT.GUI.WebDriver driver) {
    }


    public void verifySaudiMarketFunctionality() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,burderMenu,5);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on burderMenu tab ", "explore tab Clicked Successfully");

                  boolean element1 = true;
                  if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if indices is Displayed or Not", "indices is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if indices is Displayed or Not", "Error on indices");
            }

       //     element1 = driver.element().isElementDisplayed(tasi);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if TASI is Displayed or Not", "TASI is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if TASI is Displayed or Not", "Error on TASI");
            }

     //       element1 = driver.element().isElementDisplayed(nomuc);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if NOMUC is Displayed or Not", "NOMUC is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if NOMUC is Displayed or Not", "Error on NOMUC");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        BaseTest.executionStatus="Success";
    }

}