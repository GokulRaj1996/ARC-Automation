package Pages.Superapp.IOS;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.File;
import java.io.IOException;

public class PowerOfAttorney {

    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public PowerOfAttorney(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////

    private final By newRequest_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/submit_request");
    private final By procedureType_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/poa_dropdown_dropdown");
    private final By liquidate_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/radio_button_sheet_container_0");
    private final By proceed_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed");
//    private final By doc1 = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[15]");
    private final By doc1 = AppiumBy.accessibilityId("com.alrajhicapital:id/upload_file_doc_press");
    private final By doc2 = AppiumBy.accessibilityId("com.alrajhicapital:id/legal_agent_press");
    private final By doc3 = AppiumBy.accessibilityId("com.alrajhicapital:id/death_certificate_press");
    private final By doc4 = AppiumBy.accessibilityId("com.alrajhicapital:id/inventory_of_heirs_press");
    private final By doc5 = AppiumBy.accessibilityId("com.alrajhicapital:id/issued_poa_press");

        public static void main(String[] args) {
            // Your code goes here
            System.out.println("200".length());
        }



    ////////// Actions //////////

    @Step("Click on New Request")
    public PowerOfAttorney clickOnNwRequest() {
        driver.element().verifyThat(newRequest_BTN).exists().perform();
        driver.element().click(newRequest_BTN);
        Report.ReportManager.LogResult("micPass", "tap on New Request", "New Request Clicked Successfully");
        return this;
    }

    @Step("Click on procedure type DM")
    public PowerOfAttorney clickOnProcedureDM() {
        driver.touch().tap(procedureType_DM);
        Report.ReportManager.LogResult("micPass", "tap on procedure type DM", "Clicked Successfully");
        return this;
    }

    @Step("Click on Liquidate securities")
    public PowerOfAttorney selectLiquidateOption() {
        driver.touch().tap(liquidate_Option);
        Report.ReportManager.LogResult("micPass", "tap on Liquidate securities", "Clicked Successfully");
        return this;
    }

    @Step("Click on Proceed btn")
    public PowerOfAttorney clickOnProceed() {
        driver.touch().tap(proceed_BTN);
        Report.ReportManager.LogResult("micPass", "tap on proceed_BTN", "Clicked Successfully");
        return this;
    }

    @Step("Upload the required Docs")
    public PowerOfAttorney uploadReqDocs() throws IOException {
        String FilePath = System.getProperty("user.dir") + "/src/test/resources/testDataFiles/pdf.pdf";
//        String FilePath ="C:\\Users\\rhussein\\IdeaProjects\\ARCSuperAppAutomation\\src\\test\\resources\\testDataFiles\\pdf.pdf";
//        driver.getDriver().findElement(doc1).sendKeys("C:\\Users\\rhussein\\IdeaProjects\\ARCSuperAppAutomation\\src\\test\\resources\\testDataFiles\\pdf.pdf");
        System.out.println("The File Path Is " +FilePath );
//        driver.element().type(doc1, FilePath);
//        driver.pushFile("@com.browserstack.Sample-iOS:documents/image.jpg", new File("/Users/johndoe/Desktop/image.jpg"));
//        ((IOSDriver) driver.getDriver()).pushFile("@com.browserstack.Sample-iOS:documents/pdf.pdf",new File(FilePath));
        driver.getDriver().findElement(doc1).sendKeys(FilePath);
//        driver.touch().tap(doc1);
        Report.ReportManager.LogResult("micPass", "Upload the required Docs", "Uploaded Successfully");
        return this;
    }


}
