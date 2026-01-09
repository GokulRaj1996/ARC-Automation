package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InvestmentFundsDetailsPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public InvestmentFundsDetailsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////
    private final By fundDetailsCard = AppiumBy.accessibilityId("com.alrajhicapital:id/if_fund_detail_product_fund");
    private final By investBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/invest_button");

    /// Actions ///

    @Step("Verify on Funds details card")
    public InvestmentFundsDetailsPage verifyOnFundDetailsCard(){
        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(fundDetailsCard).exists().perform();
        ReportManager.LogResult("micPass","verify On Fund Details Card","verify On Fund Details Card verified Sucessfully");
        return this;
    }
    @Step("Click on invest button")
    public InvestmentFundsDetailsPage clickOnInvestBtn(){
        ReportManager = new ReportManager(driver);
        driver.touch().tap(investBtn);
        ReportManager.LogResult("micPass","click On invest btn","btn clicked Sucessfully");
        return this;
    }

}
