package Pages.ROBO.Regression.IOS;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import lombok.EqualsAndHashCode;
import org.openqa.selenium.By;

public class RealMoneyPortfolioPage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public RealMoneyPortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By dollarSymbol = By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.widget.ImageView[3]");
    public static final By invest = By.xpath("//android.view.View[@content-desc=\"Invest\n" + "now\"]");
    public static final By withdraw = By.xpath("//android.view.View[@content-desc=\"Withdraw\"]");
    public static final By returnTab = By.xpath("((//android.widget.ScrollView)/android.view.View)[1]");
    public static final By valueTab = By.xpath("((//android.widget.ScrollView)/android.view.View)[2]");
    public static final By detailsTab = By.xpath("((//android.widget.ScrollView)/android.view.View)[3]");
    public static final By returnGraph = By.xpath("((//android.widget.ScrollView)/android.view.View)[4]");
    public static final By valueGraph = By.xpath("((//android.widget.ScrollView)/android.view.View)[4]/android.view.View");
    public static final By composition = AppiumBy.accessibilityId("Composition");
    public static final By history = AppiumBy.accessibilityId("History");
    public static final By more = AppiumBy.accessibilityId("More");
    public static final By assertClasses = By.xpath("((//android.widget.ScrollView)/android.view.View)[1]");
    public static final By regions = By.xpath("((//android.widget.ScrollView)/android.view.View)[2]");
    public static final By sectors = By.xpath("((//android.widget.ScrollView)/android.view.View)[3]");
    public static final By emptyPlace = By.xpath("//android.view.View[@content-desc=\"Scrim\"]");
    public static final By nameOrPhoto = AppiumBy.accessibilityId("Name or photo\n" +
            "Only Money RR New 40");
    public static final By riskProfile = AppiumBy.accessibilityId("Risk profile\n" +
            "Moderately Conservative");
    public static final By reassesCompletely = AppiumBy.accessibilityId("Reassess completely\n" +
            "Takes up to 5 mins");
    public static final By editProfile = AppiumBy.accessibilityId("Edit portfolio");

    public final static By crossIcon = By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage");
    public final static By activityTab = AppiumBy.accessibilityId("Activity\n" +
            "Tab 1 of 3");
    public final static By fundingTab = AppiumBy.accessibilityId("Funding\n" +
            "Tab 2 of 3");
    public final static By costsTab = AppiumBy.accessibilityId("Costs\n" +
            "Tab 3 of 3");
    public final static By assetsTab = AppiumBy.accessibilityId("Asset classes\n" +
            "Tab 1 of 3");
    public final static By regionsTab = AppiumBy.accessibilityId("Regions\n" +
            "Tab 2 of 3");
    public final static By setorsTab = AppiumBy.accessibilityId("Sectors\n" +
            "Tab 3 of 3");
    //public static final By activePortfolio=By.xpath("//android.view.View[contains(@content-desc,\"Only Money\")]");
   // public static final By activePortfolio_Click=By.xpath("(//android.view.View[@content-desc=\"Capital protection\n" +        "WAITING FOR FUNDS\"])[3]");
    public RealMoneyPortfolioPage clickDollarSymbol() {
        try {
            driver.element().click(dollarSymbol);
            ReportManager.LogResult("micPass", "Verify Click Dollar", "Successfully Clicked the Dollar");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Dollar", "Error Clicked the Dollar");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public RealMoneyPortfolioPage clickWithdraw_DollarSymbol() {
        try {

            driver.element().click(withdraw);
            ReportManager.LogResult("micPass", "Verify Click Withdraw", "Successfully Clicked the Withdraw");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Withdraw", "Error Clicked the Withdraw");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public RealMoneyPortfolioPage verify_Investment_Withdraw_Options() {
        try {

            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify display the Invest Option under the Active Portfolios", "Successfully Verify display the Invest Option under the Active Portfolios");
            driver.element().isElementDisplayed(withdraw);
            ReportManager.LogResult("micPass", "Verify display the Withdraw Option under the Active Portfolios", "Successfully Verify display the Withdraw Option under the Active Portfolios");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Withdraw", "Error Clicked the Withdraw");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public RealMoneyPortfolioPage clickInvest_DollarSymbol() {
        try {

            driver.element().click(invest);
            ReportManager.LogResult("micPass", "Verify Click Invest", "Successfully Clicked the Invest");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Invest", "Error Clicked the Invest");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On More Button")
    public RealMoneyPortfolioPage clickOnMore() {
        try {

            driver.element().click(more);
            ReportManager.LogResult("micPass", "Verify Click More Button", "Successfully Clicked the More button");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click More button", "Error Clicked the More button");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On More Button")
    public RealMoneyPortfolioPage clickOnNameOrPhoto() {
        try {
            Thread.sleep(3000);
            driver.element().click(nameOrPhoto);
            ReportManager.LogResult("micPass", "Verify Click More Button", "Successfully Clicked the More button");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click More button", "Error Clicked the More button");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Risk Profile")
    public RealMoneyPortfolioPage clickOnRiskProfile() {
        try {

            driver.element().click(riskProfile);
            ReportManager.LogResult("micPass", "Verify Click RiskProfile", "Successfully Clicked the RiskProfile");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click RiskProfile", "Error Clicked the RiskProfile");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Reassess Completely")
    public RealMoneyPortfolioPage clickOnReassessCompletely() {
        try {
            driver.element().click(reassesCompletely);
            ReportManager.LogResult("micPass", "Verify Click ReassessCompletely", "Successfully Clicked the ReassessCompletely");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click ReassessCompletely", "Error Clicked the ReassessCompletely");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On EditProfile in RealMoney Portfolio")
    public RealMoneyPortfolioPage clickOnEditProfile() {
        try {

            driver.element().click(editProfile);
            ReportManager.LogResult("micPass", "Verify Click ReassessCompletely", "Successfully Clicked the ReassessCompletely");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click ReassessCompletely", "Error Clicked the ReassessCompletely");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Cross Icon")
    public RealMoneyPortfolioPage clickCrossIcon() throws InterruptedException {
        try {
            Thread.sleep(3000);
            driver.element().click(crossIcon);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On History")
    public RealMoneyPortfolioPage clickOnHistory() throws InterruptedException {
        try {
            driver.element().click(history);
            ReportManager.LogResult("micPass", "Click on History", "Clicked on History");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on History", "Error Clicked on History");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Activity")
    public RealMoneyPortfolioPage clickOnActivity() throws InterruptedException {
        try {
            driver.element().click(activityTab);
            ReportManager.LogResult("micPass", "Click on Activity", "Clicked on Activity");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Activity", "Error Clicked on Activity");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Funding")
    public RealMoneyPortfolioPage clickOnFunding() throws InterruptedException {
        try {
            driver.element().click(fundingTab);
            ReportManager.LogResult("micPass", "Click on Funding", "Clicked on Funding");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Funding", "Error Clicked on Funding");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On CostsTab")
    public RealMoneyPortfolioPage clickOnCostsTab() throws InterruptedException {
        try {
            driver.element().click(costsTab);
            ReportManager.LogResult("micPass", "Click on CostsTab", "Clicked on CostsTab");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on CostsTab", "Error Clicked on CostsTab");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Composition")
    public RealMoneyPortfolioPage clickOnCompostion() {
        try {
            driver.element().click(composition);
            ReportManager.LogResult("micPass", "Click on Composition", "Clicked On Composition Sucessfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Composition", "Error Clicked On Composition Sucessfull");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On AssetsTab")
    public RealMoneyPortfolioPage clickOnAssetsTab() throws InterruptedException {
        try {
            driver.element().click(assetsTab);
            ReportManager.LogResult("micPass", "Click on AssetsTab", "Clicked on AssetsTab");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on AssetsTab", "Error Clicked on AssetsTab");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On RegionsTab")
    public RealMoneyPortfolioPage clickOnRegionsTab() throws InterruptedException {
        try {
            driver.element().click(regionsTab);
            ReportManager.LogResult("micPass", "Click on RegionsTab", "Clicked on RegionsTab");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on RegionsTab", "Error Clicked on RegionsTab");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On SectorsTab")
    public RealMoneyPortfolioPage clickOnSectorsTab() throws InterruptedException {
        try {
            driver.element().click(setorsTab);
            ReportManager.LogResult("micPass", "Click on SectorsTab", "Clicked on SectorsTab");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on SectorsTab", "Error Clicked on SectorsTab");

            e.printStackTrace();
        }
        return this;
    }
}


