package Pages.UPM.IOS;

import Helper.utils;
import Pages.Superapp.IOS.PopUps;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;
import java.time.Instant;

import static Helper.ExcelReader.*;
//import static Helper.ExcelReader2.*;
import static Random.Random.GeneratingRandomStringBounded;

public class AuthenticationPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public AuthenticationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By Nid_In = AppiumBy.accessibilityId("com.alrajhicapital:id/authentication_national_id_iqama_input");
    private final By MobileNo_In = AppiumBy.accessibilityId("com.alrajhicapital:id/authentication_mobile_number_input");
    private final By confirm_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/authentication_confirm_button");
    private final By closeKeyBoard_icon = AppiumBy.accessibilityId("com.alrajhicapital:id/i");


    /// Actions ///


    public String EnterNidAndMobile(String filepath, String SheetName, String flag) throws InterruptedException {
        Object numbers = freaddata_diff(filepath, SheetName);
        String FullString = numbers.toString();
        String ID = GetID(FullString);
        System.out.println("The ID is  " + ID);
        ID_UPM = ID;
        if (flag.equalsIgnoreCase("Adult")) {
            String MobileNumber = GetMobileNumber(FullString);
            Mobile_UPM = MobileNumber;
            System.out.println("The mobile number is " + Mobile_UPM);
        } else if (flag.equalsIgnoreCase("Minor")) {

            String FatherMobileNumber = GetFatherNumber(FullString);
            Mobile_UPM = FatherMobileNumber;
            System.out.println("The Father Mobile Number is " + Mobile_UPM);
        }

        driver.element().verifyThat(Nid_In).exists().perform();
        driver.element().typeAppend(Nid_In, ID);
        Report.ReportManager.LogResult("micPass", "Enter Nid And Mobile Number", "Nid And Mobile Number entered Successfully");
        driver.element().verifyThat(MobileNo_In).exists().perform();
        driver.element().typeAppend(MobileNo_In, Mobile_UPM);
        utils.tapByLocation(driver,200,540);
        Report.ReportManager.LogResult("micPass", "Enter Mobile Number", "Mobile Number entered Successfully");
        clickonConfirmBtn();
        return ID;
    }

    @Step("Enter Nid And Mobile Number")
    public AuthenticationPage EnterNidAndMobileNumber(String filePath, String sheetName, String ColName, String flag) throws InterruptedException {
        // Record start time
        long startTime = System.currentTimeMillis();
        System.out.println("The flag status now before while is : " + UPM_Flag);
        UPM_Flag = true;
        while (UPM_Flag) {
            System.out.println("The UPM_Flag is now : " + UPM_Flag);
            String ID = EnterNidAndMobile(filePath, sheetName, flag);
            new OtpPage(driver).EnterOTP();
            new PopUps(driver).waitForLoaderToDisappear();
            UPM_Flag =false;
//                    .CheckTheMobileNumberAndProceed()
//                    .checkIfUserOnboarded(filePath, sheetName, ColName, ID);
        }
        // Record end time
        long endTime = System.currentTimeMillis();

        // Calculate time taken
        double durationInMillis = (endTime - startTime) / 1000.0;

        System.out.println("Time taken: " + durationInMillis + " seconds");
        return this;
    }

    @Step("Enter Nid And Mobile Number")
    public AuthenticationPage enterNidAndMobileNumber(String id, String mobileNumber){
        driver.element().verifyThat(Nid_In).exists().perform();
        driver.element().typeAppend(Nid_In,id);
        driver.element().verifyThat(MobileNo_In).exists().perform();
        driver.element().typeAppend(MobileNo_In,mobileNumber);
        driver.element().click(confirm_Btn);
        Report.ReportManager.LogResult("micPass", "Enter Nid And Mobile Number", "Nid And Mobile Number entered Successfully");
        return this;
    }


    @Step("Enter Nid And Mobile Number")
    public AuthenticationPage EnterNidAndMobileNumberNoReadingFromFile(String NID, String MobileNumber) throws InterruptedException {
        driver.element().verifyThat(Nid_In).exists().perform();
        driver.element().typeAppend(Nid_In, NID);
        Report.ReportManager.LogResult("micPass", "Enter Nid And Mobile Number", "Nid And Mobile Number entered Successfully");

        driver.element().verifyThat(MobileNo_In).exists().perform();
        driver.element().typeAppend(MobileNo_In, MobileNumber);
        utils.tapByLocation(driver,200,540);
        Report.ReportManager.LogResult("micPass", "Enter Mobile Number", "Mobile Number entered Successfully");
        return this;
    }

    @Step("Enter Nid And Random Mobile Number")
    public AuthenticationPage EnterNidAndRandomMobileNumber(String NID) throws InterruptedException {
        driver.element().verifyThat(Nid_In).exists().perform();
        driver.element().typeAppend(Nid_In, NID);
        Report.ReportManager.LogResult("micPass", "Enter Nid And Mobile Number", "Nid And Mobile Number entered Successfully");
        String RandomMobile = GeneratingRandomStringBounded(5);
        String FullMobileNum = "5746" + RandomMobile;
        driver.element().verifyThat(MobileNo_In).exists().perform();
        driver.element().typeAppend(MobileNo_In, FullMobileNum);
        utils.tapByLocation(driver,200,540);
        Report.ReportManager.LogResult("micPass", "Enter Random Mobile Number", "Random Mobile Number entered Successfully");

        return this;
    }

    @Step("Click on confirm button")
    public AuthenticationPage clickonConfirmBtn() {
        driver.element().verifyThat(confirm_Btn).exists().perform();
        driver.element().click(confirm_Btn);
        Report.ReportManager.LogResult("micPass", "Click on confirm button", "Confirm btn clicked Successfully");
        return this;
    }

    @Step("Validate back to enter the Correct mobile number")
    public AuthenticationPage validateBackToEnterCorrectMobileNo() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(MobileNo_In).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate back to enter the Correct mobile number", "validation happened Successfully");
        return this;
    }


}
