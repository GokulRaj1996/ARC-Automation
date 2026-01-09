package Pages.Superapp.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class FamilyMembersPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public FamilyMembersPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By yourNationalIdentity_TXT = By.id("com.alrajhicapital:id/familyMember_text_Your_National_Identity_Number");
    //  Your National Identity Number
    private final By addFamilyMembers_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/get_family_members_button");
    private final By nationalID_Input = AppiumBy.accessibilityId("com.alrajhicapital:id/familyMember_iqama_national_id_input");
    private final By getFamilyMembers_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_iqama_get_family_members_button");
    private final By success_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    //    private final By gotIt_BTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By familyMembersTitle_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By familyMembers_TXT = AppiumBy.accessibilityId("sectionTitle_family_members_text");
    private final By firstFMBox = By.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/view_item\"])[5]");
    private final By sheetDiscriptionMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_description");
    private final By sheetTitleMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By ok_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
//    private final By onBoardingNonARB_BTN = By.id("com.alrajhicapital:id/family_member_card_button_1000009259");
//    private final By onBoardingARB_BTN = By.id("com.alrajhicapital:id/family_member_card_0_action_button");
//    private final By viewHolding_BTN = By.id("com.alrajhicapital:id/family_member_card_button_1000009010");
    private final By amount_Info = AppiumBy.accessibilityId("com.alrajhicapital:id/home_if_portfolio_card_0_portfolio_amount");
    private final By minorPortfolio_Box = AppiumBy.accessibilityId("com.alrajhicapital:id/if_minor_portfolio_fund_card_0");
    private final By allFunds_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/all_funds");
    private final By switchToMain_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_text_mainAccountSwitch_text_button");


//    private final By sonRelation_VTXT = By.xpath("(//android.widget.TextView[@text=\"Son\"])[1]");
//    private final By idNum_TXT = By.xpath("(//android.widget.TextView[@text=\"ID Number\"])[1]");
//    private final By dOB_TXT = By.xpath("(//android.widget.TextView[@text=\"Date of Birth\"])[1]");
//    private final By name_TXT = By.xpath("(//android.widget.TextView[@text=\"Name\"])[1]");

    private By onboard_BTN(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_card_" + index + "_action_button");
    }
    private By dOB_TXT(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_card_" + index + "_2_text_dependent_label_text");
    }

    private By name_TXT(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_card_" + index + "_text_name");
    }

    private By idNum_TXT(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_card_" + index + "_1_text_dependent_label_text");
    }

    private By sonRelation_VTXT(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_card_" + index + "_0_text_dependent_label_value");
    }

    private By onBoardingStatus_TXT(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/family_member_card_" + index + "_status_text");
    }


    /// Actions ///

    @Step("Enter the Family Member National ID")
    public FamilyMembersPage enterFMID(String FamilyID) throws InterruptedException {
        driver.element().verifyThat(nationalID_Input).exists().perform();
        driver.element().typeAppend(nationalID_Input, FamilyID);
        utils.tapByLocation(driver,200,570);
        Report.ReportManager.LogResult("micPass", "Enter the Family Member National ID", "Entered Successfully");
        return this;
    }

    @Step("Click On Add Family Members the second screen")
    public FamilyMembersPage clickToGetFamilyMembers() {
        driver.element().verifyThat(getFamilyMembers_BTN).exists().perform();
        driver.element().click(getFamilyMembers_BTN);
        Report.ReportManager.LogResult("micPass", "Click On Add Family Members", "Clicked Successfully");
        return this;
    }

    @Step("Click On Add Family Members the first screen")
    public FamilyMembersPage clickOnAddFamilyMembers() {
        driver.element().verifyThat(addFamilyMembers_BTN).exists().perform();
        driver.element().click(addFamilyMembers_BTN);
        Report.ReportManager.LogResult("micPass", "Click On Add Family Members", "Clicked Successfully");
        return this;
    }


    @Step("Validate Family Members has been added")
    public FamilyMembersPage validateFamilyMemberAdded(String Mssg) {
        driver.element().verifyThat(sheetTitleMssg).text().isEqualTo(Mssg);
        driver.touch().tap(ok_BTN);
        Report.ReportManager.LogResult("micPass", "Validate Family Members has been added", "Validated Successfully");
        return this;
    }

    @Step("Click on onboarding btn for NonARB")
    public FamilyMembersPage clickOnOnboardingMinorNonARB() {
//        driver.element().touch().swipeElementIntoView("Oula ALWDANI");
        driver.element().verifyThat(onboard_BTN(0)).exists().perform();
        driver.element().click(onboard_BTN(0));
        Report.ReportManager.LogResult("micPass", "Validate error message for NonARB minor onboarding", "Validated Successfully");
        return this;
    }

    @Step("Click on onboarding btn for ARB")
    public FamilyMembersPage clickOnOnboardingMinorARB() {
        driver.element().verifyThat(onboard_BTN(0)).exists().perform();
        driver.element().click(onboard_BTN(0));
        Report.ReportManager.LogResult("micPass", "Validate error message for NonARB minor onboarding", "Validated Successfully");
        return this;
    }

    @Step("click on switch to main btn")
    public FamilyMembersPage clickOnSwitchToMainBtn() {
        driver.element().verifyThat(switchToMain_Btn).exists().perform();
        driver.element().click(switchToMain_Btn);
        Report.ReportManager.LogResult("micPass", "click on switch to main btn", "clicked Successfully");
        return this;
    }
    @Step("Validate error message for NonARB minor onboarding")
    public FamilyMembersPage validateErrorMssgNonARBMinor() {
        driver.element().verifyThat(sheetTitleMssg).text().contains("Error");
        driver.element().verifyThat(sheetDiscriptionMssg).text().contains("Minor should have Alrajhi Bank account in order to proceed with onboarding");
        driver.element().click(ok_BTN);
        Report.ReportManager.LogResult("micPass", "Validate error message for NonARB minor onboarding", "Validated Successfully");
        return this;
    }

    @Step("Click On View Holding")
    public FamilyMembersPage clickOnViewHolding() {
        driver.element().verifyThat(onboard_BTN(0)).exists().perform();
        driver.element().click(onboard_BTN(0));
        Report.ReportManager.LogResult("micPass", "Click On View Holding", "Clicked Successfully");
        return this;
    }

    @Step("Validate that the guardian can't take any action")
    public FamilyMembersPage validateNoActionForTheGuardian() {
        driver.element().verifyThat(amount_Info).exists().perform();
        driver.element().click(amount_Info);
        driver.element().verifyThat(minorPortfolio_Box).exists().perform();
        driver.element().click(minorPortfolio_Box);
        driver.element().verifyThat(allFunds_Tab).exists().perform(); //  to verify that nothing happen after click on the portfolio
        Report.ReportManager.LogResult("micPass", "Validate that the guardian can't take any action", "Validated Successfully");
        return this;
    }


    @Step("Validate Family Members Details")
    public FamilyMembersPage validateFamilyMembersDetails() throws InterruptedException {
        driver.element().verifyThat(sonRelation_VTXT(0)).text().isEqualTo("Son");
        for (int i = 0; i <= 1; i++) {
            driver.element().verifyThat(dOB_TXT(i)).text().isEqualTo("Date of Birth");
            driver.element().verifyThat(name_TXT(i)).text().isEqualTo("Name");
            driver.element().verifyThat(idNum_TXT(i)).text().isEqualTo("ID Number");
            driver.element().verifyThat(onBoardingStatus_TXT(i)).text().isEqualTo("Not Onboarded");
        }
        utils.MoveToByCoordinates(driver, 507, 1914, 525, 465);

        driver.element().verifyThat(dOB_TXT(2)).text().isEqualTo("Date of Birth");
        driver.element().verifyThat(name_TXT(2)).text().isEqualTo("Name");
        driver.element().verifyThat(idNum_TXT(2)).text().isEqualTo("ID Number");
        driver.element().verifyThat(onBoardingStatus_TXT(2)).text().isEqualTo("Not Onboarded");


        Report.ReportManager.LogResult("micPass", "Validate Family Members Details", "Validated Successfully");
        return this;
    }


}
