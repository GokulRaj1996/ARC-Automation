package Pages.ROBO.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS {

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By selectCashSource = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/robo_cash_source\"]");
    public final static By transfer = By.id("com.alrajhicapital:id/transfer");

    public final static By aIRajhiCapitalAccount = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/robo_cash_source_1\"]");
    public final By availableCash_ARB_Account = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/selected_arb_acc_0\"]");


    public Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS VerifyAccountDetails() {
        try {
            String s2 = " Available Cash: ￂﾠ0.00 SAR ";
            driver.element().click(selectCashSource);
            driver.element().click(aIRajhiCapitalAccount);
            String s1 = driver.element().getText(availableCash_ARB_Account);
            System.out.println(s1);
            boolean cash = s1.contains(s2);
            if (cash == true) {
                ReportManager.LogResult("micPass", "Verify the Balance Cash and Account Name", "Successfully Verified the Balance Cash and Account Name");
            } else {
                ReportManager.LogResult("micFail", "Verify the Balance Cash and Account Name", "Error Verified the Balance Cash and Account Name");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
}
