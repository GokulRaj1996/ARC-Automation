package Pages.Superapp.IOS;

import Helper.utils;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.List;

public class CashOverviewPage {
    private final SHAFT.GUI.WebDriver driver;

    //Constructor
    public CashOverviewPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ///////////// locators /////////////
    private final By totalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/total_cash_text");
    private final By transactions_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/cash_overview_transactions_button");
    private final By accountsAndCards_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/cash_overview_accounts_cards_button");
    private final By walletAvailableCash = AppiumBy.accessibilityId("com.alrajhicapital:id/main_wallet_available_cash");
    private final By walletBlocked = AppiumBy.accessibilityId("com.alrajhicapital:id/main_wallet_blocked_unsettled");
    private final By saudiTotalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_cash_item_total");
    private final By saudiPortfolioCount = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_cash_item_portfolios_count");
    private final By saudiBlocked = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_cash_item_blocked_unsettled");
    private final By saudiAvailableCash = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_cash_item_available_cash");
    private final By mutualTotalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/am_cash_item_total");
    private final By mutualPortfolioCount = AppiumBy.accessibilityId("com.alrajhicapital:id/am_cash_item_portfolios_count");
    private final By mutualAvailableCash = AppiumBy.accessibilityId("com.alrajhicapital:id/am_cash_item_available_cash");
    private final By mutualBlocked = AppiumBy.accessibilityId("com.alrajhicapital:id/am_cash_item_blocked_unsettled");
    private final By internationalTotalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_item_total");
    private final By internationalPortfolioCount = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_item_portfolios_count");
    private final By internationalBlocked = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_item_blocked_unsettled");
    private final By internationalAvailableCash = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_item_available_cash");
    private final By crowdFundAvailableCash = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_cash_item_available_cash");
    private final By viewPortfolios = AppiumBy.xpath("//*[@label='View portfolios']");
    private final By copyIbanBtn = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/c\" and @label=\"\uE932\"]");
    private final By copiedAnimation = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"toastAnimatedContainer\"]");

    private By internationalPortfolio(int index){
      return   AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_item_"+index+"_item_press");
    }
    private By internationalPortfolioCash(int index){
      return   AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_item_"+index+"_total");
    }

    ///////////// Actions ///////////////

    @Step("verify on copy iban btn")
    public CashOverviewPage verifyOnCopyIbanBtn() {
        driver.element().verifyThat(copyIbanBtn).exists().perform();
        driver.element().click(copyIbanBtn);
        driver.element().verifyThat(copiedAnimation).text().contains("Copied ! Account IBAN is copied");
        Report.ReportManager.LogResult("micPass", "verify on copy iban btn", "verified Successfully");
        return this;
    }

    public String sumAllAvailableCash() {
        String walletCash = driver.element().getText(walletAvailableCash).split(" ")[0].replace(",", "");
        double walletCashDouble = Double.parseDouble(walletCash);
        String saudiCash = driver.element().getText(saudiAvailableCash).split(" ")[0].replace(",", "");
        double saudiCashDouble = Double.parseDouble(saudiCash);
        String mutualCash = driver.element().getText(mutualAvailableCash).split(" ")[0].replace(",", "");
        double mutualCashDouble = Double.parseDouble(mutualCash);
        String internationalCash = driver.element().getText(internationalAvailableCash).split(" ")[0].replace(",", "");
        double internationalCashDouble = Double.parseDouble(internationalCash);
        String crowdFundCash = driver.getDriver().findElements(crowdFundAvailableCash).get(1).getText().split(" ")[0].replace(",", "");
        double crowdFundCashDouble = Double.parseDouble(crowdFundCash);
        String  totalAvailableCash = String.format("%.2f",(walletCashDouble
                + saudiCashDouble + mutualCashDouble + internationalCashDouble + crowdFundCashDouble));
        System.out.println("Total actual cash: " + totalAvailableCash);
        return totalAvailableCash;
    }

    @Step("verify cash overview fields")
    public CashOverviewPage verifyCashOverview() {
        driver.element().verifyThat(totalCash).exists().perform();
        driver.element().verifyThat(transactions_btn).exists().perform();
        driver.element().verifyThat(accountsAndCards_btn).exists().perform();
        driver.element().verifyThat(saudiTotalCash).exists().perform();
        driver.element().verifyThat(saudiAvailableCash).exists().perform();
        driver.element().verifyThat(saudiBlocked).exists().perform();
        driver.element().verifyThat(saudiPortfolioCount).exists().perform();
        driver.element().verifyThat(mutualTotalCash).exists().perform();
        driver.element().verifyThat(mutualAvailableCash).exists().perform();
        driver.element().verifyThat(mutualBlocked).exists().perform();
        driver.element().verifyThat(mutualPortfolioCount).exists().perform();
        driver.element().verifyThat(internationalTotalCash).exists().perform();
        driver.element().verifyThat(internationalBlocked).exists().perform();
        driver.element().verifyThat(internationalAvailableCash).exists().perform();
        driver.element().verifyThat(internationalPortfolioCount).exists().perform();
        driver.element().verifyThat(walletBlocked).exists().perform();
        driver.element().verifyThat(walletAvailableCash).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify cash overview fields", "verified Successfully");
        return this;
    }
    @Step("verify on total cash balance")
    public CashOverviewPage verifyTotalBalance() {
        driver.element().verifyThat(totalCash).text().contains("﷼");
        String totalCashBalance = driver.element().getText(totalCash).split(" ")[0].replace(",", "");
//        BigDecimal totalAvailableCash = BigDecimal.valueOf(Double.parseDouble(totalCashBalance));
        System.out.println("total expected cash: " + totalCashBalance);
        Assert.assertEquals(sumAllAvailableCash(), totalCashBalance);
        Report.ReportManager.LogResult("micPass", "verify on total cash balance", "verified Successfully");
        return this;
    }
    @Step("verify on international portfolio list")
    public CashOverviewPage verifyOnIntPortfolioList() throws InterruptedException {
        int x = driver.element().getElementsCount(viewPortfolios);
        driver.getDriver().findElements(viewPortfolios).get(x - 2).click();
        driver.element().verifyThat(internationalPortfolioCash(0)).exists().perform();
        utils.swipeIOS(driver,"UP");
        for(int i=0; i<4 ; i++){
          if(utils.waitForElementToPresentBoolean(driver,internationalPortfolioCash(i),3)){
              String cash = driver.element().getText(internationalPortfolioCash(i)).split(" ")[0];
//              driver.element().assertThat(internationalPortfolioCash(i)).text().doesNotEqual("0.00");
              Assert.assertNotEquals(cash,"0.00");
          }
        }
        Report.ReportManager.LogResult("micPass", "click on explore tab", "explore tab clicked Successfully");
        return this;
    }



}
