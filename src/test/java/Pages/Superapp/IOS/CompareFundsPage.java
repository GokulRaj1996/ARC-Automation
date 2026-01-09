package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CompareFundsPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public CompareFundsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// Locators ///

    private final By downArrow = AppiumBy.accessibilityId("com.alrajhicapital:id/compare_am_fund_arrow_down");
    private final By termsAndConditionsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_4");
    private final By mySuitabilityTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_3");
    private final By fundObjectiveTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_2");
    private final By keyInformationTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private final By overviewTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_0");
    private final By firstTermsAConditionsLink = AppiumBy.accessibilityId("com.alrajhicapital:id/if_fund_detail_terms_conditions_view_button_selected");
    private final By secondTermsAConditionsLink = AppiumBy.accessibilityId("com.alrajhicapital:id/if_fund_detail_terms_conditions_view_button_comparable");
    private final By TermsAConditionsTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");

    private final By firstClassification_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/classification_text_0");
    private final By firstDesire_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/fund_text_1_0");
    private final By firstInvestObjective_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/objective_text_0");
    private final By secondClassification_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/classification_text_1");
    private final By secondDesire_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/fund_text_1_1");
    private final By secondInvestObjective_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/objective_text_1");

    private final By firstFundObjective_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/fund_obj_0_objectives");
    private final By secondFundObjective_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/fund_obj_1_objectives");

    private final By firstProduct_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/compare_selected_product");
    private final By secondProduct_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/compare_compared_product");
    private final By minRedemption_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_0");
    private final By lastPricingDate_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_1");
    private final By minFundAmount_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_2");
    private final By minSubscription_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_3");
    private final By minAdditionalSubscription_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_4");

    private final By dividend_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_0");
    private final By riskLevel_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_1");
    private final By subscriptionFee_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_2");
    private final By evaluation_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_3");
    private final By redemptionFees_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_4");
    private final By viewMore_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_dashboard_market_indices_view_more_button");
    private final By inceptionPrice_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_5");
    private final By fundCurrency_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_6");
    private final By inceptionDate_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_7");
    private final By changeSinceInception_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/title_8");
    private final By viewLess_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_dashboard_market_indices_view_more_button");

    private final By firstFundTitle_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/compare_fund_0");
    private final By firstFundType_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Investment Funds\"])[1]");
    private final By firstFundPrice_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/price_text_0");
    private final By firstFundPercentage_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/gain_loss_value_percentage_0");
    private final By secondFundTitle_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/compare_fund_1");
    private final By secondFundType_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Investment Funds\"])[2]");
    private final By secondFundPrice_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/price_text_1");
    private final By secondFundPercentage_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/gain_loss_value_percentage_1");


    private By InvestBTN(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/am_compare_invest_" + index);
    }

    /// Actions ///

    @Step("click on down arrow btn")
    public CompareFundsPage clickOnDownArrowBtn() {
        driver.element().verifyThat(downArrow).exists().perform();
        driver.touch().tap(downArrow);
        Report.ReportManager.LogResult("micPass", "click on down arrow btn", "down arrow button clicked Successfully");
        return this;
    }

    @Step("click on invest btn")
    public CompareFundsPage clickOnInvestBtn(String index) {
        driver.element().verifyThat(InvestBTN(index)).exists().perform();
        driver.touch().tap(InvestBTN(index));
        Report.ReportManager.LogResult("micPass", "click on invest btn", "button clicked Successfully");
        return this;
    }

    @Step("Click on Terms And Conditions Tab")
    public CompareFundsPage clickOnTermsAndConditionsTab() {
        driver.element().verifyThat(termsAndConditionsTab).exists().perform();
        driver.touch().tap(termsAndConditionsTab);
        Report.ReportManager.LogResult("micPass", "click on Terms And Conditions Tab", "clicked Successfully");
        return this;
    }

    @Step("Click on My Suitability Tab")
    public CompareFundsPage clickOnMySuitabilityTab() {
        driver.element().verifyThat(mySuitabilityTab).exists().perform();
        driver.touch().tap(mySuitabilityTab);
        Report.ReportManager.LogResult("micPass", "Click on My Suitability Tab", "clicked Successfully");
        return this;
    }

    @Step("Click on Fund ObjectiveTab Tab")
    public CompareFundsPage clickOnFundObjectiveTabTab() {
        driver.element().verifyThat(fundObjectiveTab).exists().perform();
        driver.touch().tap(fundObjectiveTab);
        Report.ReportManager.LogResult("micPass", "Click on Fund ObjectiveTab Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Key Information Tab")
    public CompareFundsPage clickOnKeyInformationTab() {
        driver.element().verifyThat(keyInformationTab).exists().perform();
        driver.touch().tap(keyInformationTab);
        Report.ReportManager.LogResult("micPass", "Click on Key Information Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Overview Tab")
    public CompareFundsPage clickOnOverviewTab() {
        driver.element().verifyThat(overviewTab).exists().perform();
        driver.touch().tap(overviewTab);
        Report.ReportManager.LogResult("micPass", "Click on Overview Tab", "Clicked Successfully");
        return this;
    }




    @Step("Validate Terms And Conditions For Both MF")
    public CompareFundsPage validateTermsAConditionsTabForBothMF(String index) {
        if (index.equalsIgnoreCase("first")) {
            driver.element().verifyThat(firstTermsAConditionsLink).exists().perform();
            driver.touch().tap(firstTermsAConditionsLink);
            driver.element().verifyThat(TermsAConditionsTitle).text().isEqualTo("Terms & Conditions");
        } else if (index.equalsIgnoreCase("second")) {
            driver.element().verifyThat(secondTermsAConditionsLink).exists().perform();
            driver.touch().tap(secondTermsAConditionsLink);
            driver.element().verifyThat(TermsAConditionsTitle).text().isEqualTo("Terms & Conditions");
        }
        Report.ReportManager.LogResult("micPass", "Validate Terms And Conditions For Both MF", "Validated Successfully");
        return this;
    }

    @Step("Validate Fund Information For Both MF")
    public CompareFundsPage validateFundsInformation(String index) {
        if (index.equalsIgnoreCase("first")) {
            driver.element().verifyThat(firstFundTitle_TXT).exists().perform();
            driver.element().verifyThat(firstFundType_TXT).text().isEqualTo("Investment Funds");
            driver.element().verifyThat(firstFundPrice_TXT).exists().perform();
            driver.element().verifyThat(firstFundPercentage_TXT).exists().perform();
        } else if (index.equalsIgnoreCase("second")) {
            driver.element().verifyThat(secondFundTitle_TXT).exists().perform();
            driver.element().verifyThat(secondFundType_TXT).text().isEqualTo("Investment Funds");
            driver.element().verifyThat(secondFundPrice_TXT).exists().perform();
            driver.element().verifyThat(secondFundPercentage_TXT).exists().perform();
        }
        Report.ReportManager.LogResult("micPass", "Validate Fund Information For Both MF", "Validated Successfully");
        return this;
    }




    @Step("Validate My Suitability For Both MF")
    public CompareFundsPage validateMySuitabilityTabForBothMF(String index) {
        if (index.equalsIgnoreCase("first")) {

            driver.element().verifyThat(firstClassification_TXT).text().isEqualTo("The classification of your risk appetite level is:");
            driver.element().verifyThat(firstDesire_TXT).text().isEqualTo("which you desire to subscribe in is:");
            driver.element().verifyThat(firstInvestObjective_TXT).text().isEqualTo("Your invest objectives:");
        } else if (index.equalsIgnoreCase("second")) {
            driver.element().verifyThat(secondClassification_TXT).text().isEqualTo("The classification of your risk appetite level is:");
            driver.element().verifyThat(secondDesire_TXT).text().isEqualTo("which you desire to subscribe in is:");
            driver.element().verifyThat(secondInvestObjective_TXT).text().isEqualTo("Your invest objectives:");
        }
        Report.ReportManager.LogResult("micPass", "Validate My Suitability For Both MF", "Validated Successfully");
        return this;
    }

    @Step("Validate Fund Objective For Both MF")
    public CompareFundsPage validateFundObjectiveTabForBothMF(String index) {
        if (index.equalsIgnoreCase("first")) {
            driver.element().verifyThat(firstFundObjective_TXT).text().contains("public open-ended investment fund, which aims to generate regular income on a monthly basis through investing and effectively managing the portfolio of selected income-generating securities, such as stocks, Exchange Traded Funds, REITs, debt securities, fixed income and money market securities in accordance with Al Rajhi Capital’s Shariah Committee guidelines. ");
        } else if (index.equalsIgnoreCase("second")) {
            driver.element().verifyThat(secondFundObjective_TXT).text().contains("public open-ended investment fund, which aims to generate regular income on a monthly basis through investing mainly in REITs, equities of companies that fall under Real Estate management & development sector, in addition to the debt instruments, money market instruments and other investment funds that are compliant with the guidelines of Sharia Supervisory Committee. ");
        }
        Report.ReportManager.LogResult("micPass", "Validate Fund ObjectiveFor Both MF", "Validated Successfully");
        return this;
    }

    @Step("Validate Key Information For Both MF")
    public CompareFundsPage validateKeyInformationTabForBothMF() {
        driver.element().verifyThat(firstProduct_TXT).exists().perform();
        driver.element().verifyThat(secondProduct_TXT).exists().perform();
        driver.element().verifyThat(minRedemption_TXT).text().isEqualTo("Min Redemption");
        driver.element().verifyThat(lastPricingDate_TXT).text().isEqualTo("Last Pricing date");
        driver.element().verifyThat(minFundAmount_TXT).text().isEqualTo("Min. Level Fund Amount");
        driver.element().verifyThat(minSubscription_TXT).text().isEqualTo("Min Subscription");
        driver.element().verifyThat(minAdditionalSubscription_TXT).text().isEqualTo("Min Additional Subscription");
        Report.ReportManager.LogResult("micPass", "Validate Key Information For Both MF", "Validated Successfully");
        return this;
    }

    @Step("Validate Overview Tab For Both MF")
    public CompareFundsPage validateOverviewTabForBothMF() {
        driver.element().verifyThat(firstProduct_TXT).exists().perform();
        driver.element().verifyThat(secondProduct_TXT).exists().perform();
        driver.element().verifyThat(dividend_TXT).text().isEqualTo("Dividend");
        driver.element().verifyThat(riskLevel_TXT).text().isEqualTo("Risk Level");
        driver.element().verifyThat(subscriptionFee_TXT).text().isEqualTo("Subscription Fee");
        driver.element().verifyThat(evaluation_TXT).text().isEqualTo("Evaluation");
        driver.element().verifyThat(redemptionFees_TXT).text().isEqualTo("Redemption fees");
        driver.element().verifyThat(viewMore_BTN).exists().perform();
        driver.touch().tap(viewMore_BTN);
        driver.element().verifyThat(inceptionPrice_TXT).text().isEqualTo("Inception Price");
        driver.element().verifyThat(fundCurrency_TXT).text().isEqualTo("Fund Currency");
        driver.element().verifyThat(inceptionDate_TXT).text().isEqualTo("Inception Date");
        driver.element().verifyThat(changeSinceInception_TXT).text().isEqualTo("Change since Inception");
        driver.element().verifyThat(viewLess_BTN).exists().perform();
        driver.touch().tap(viewLess_BTN);
        driver.element().verifyThat(inceptionPrice_TXT).doesNotExist().perform();
        Report.ReportManager.LogResult("micPass", "Validate Overview Tab For Both MF", "Validated Successfully");
        return this;
    }


}
