package Pages.UPM.IOS;

import Helper.OtpReader;
import Helper.utils;
import Pages.Superapp.IOS.PopUps;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;

import java.time.Duration;
import java.time.Instant;

import static Helper.ExcelReader.StoreValue;

public class OtpPage extends BaseTest {
    private SHAFT.GUI.WebDriver driver = null;

    public OtpPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    public static final By otpContainer = AppiumBy.accessibilityId("com.alrajhicapital:id/otp_verification_otp_container");
    public static final By SendOtp_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    // New number Ids
    private final By ProceedWithNewMobileNo_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By ChangeToBankMobileNo_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_second_button_column");
    private final By OpenNafath_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/nafath_screen_continue_button");
    private final By ok_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By haveAccount_TXT = AppiumBy.accessibilityId("You already have an account");
    private final By ID_Input = AppiumBy.accessibilityId("com.alrajhicapital:id/authentication_national_id_iqama_input");
    private final By confirmMinor = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By feedbackSheet_Txt = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By MobileChangeMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");


    /// Actions ///
    @Step("Enter the Otp")
    public OtpPage EnterOTP() throws InterruptedException {
//            Thread.sleep(4000);
        utils.waitForElementToPresent(driver,otpContainer,30);
        OtpReader.sendAction(driver,"1234");
//        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        boolean eleStatus;
//        try {
//            System.out.println("Try to search on OTP input");
//            eleStatus = driver.getDriver().findElement(otpContainer).isDisplayed();
//        } catch (Exception e) {
//            eleStatus = false;
//        }
//        if (eleStatus) {
//            System.out.println("OTP input is found");
//            Actions actions = new Actions(driver.getDriver());
//            actions.sendKeys("1234").perform();
//        } else {
//            System.out.println("OTP input is NOT Found");
//        }
//        Actions actions = new Actions(driver.getDriver());
//        actions.sendKeys("1234").perform();
        ReportManager.LogResult("micPass", "Enter the Otp", "OTP Entered Successfully");
        return this;
    }

    @Step("Enter Otp")
    public OtpPage enterOtpFromMssgs() throws MessagingException, InterruptedException {
//        Thread.sleep(20000);
        Actions actions = new Actions(driver.getDriver());
        String otp = OtpReader.otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver,otp);
//        BaseTest.executionStatus = "Success";
        return this;
    }
    // Validate Mobile number message
    @Step("Validate Mobile number message ")
    public OtpPage ValidateMobileChangeMssg(String Expected) throws InterruptedException {
        driver.element().verifyThat(MobileChangeMssg).text().equalsIgnoringCaseSensitivity(Expected);
        ReportManager.LogResult("micPass", "Validate user go to nafath screen", "Validated Successfully");
        return this;
    }
    @Step("click on ok btn")
    public OtpPage clickOnOkBtn(){
        driver.element().click(ok_BTN);
        ReportManager.LogResult("micPass", "click on ok btn", "clicked Successfully");
        return this;
    }

    @Step("Click on send otp to confirm Rajhi account")
    public OtpPage ConfirmRajhiAccount() throws InterruptedException {
        if (device.equalsIgnoreCase("Android")) {
//            boolean verify ;
//            try {
//                verify = driver.getDriver().findElement(SendOtp_Btn).isDisplayed();
//            } catch (Exception e) {
//                verify = false;
//            }
            System.out.println("This user is ARB");
            driver.element().click(SendOtp_Btn).click(SendOtp_Btn);
            ReportManager.LogResult("micPass", "Click on send otp to confirm Rajhi account", "btn clicked Successfully");
            driver.element().click(otpContainer);
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys("1").perform();
            Thread.sleep(1000);
            actions.sendKeys("2").perform();
            Thread.sleep(1000);
            actions.sendKeys("3").perform();
            Thread.sleep(1000);
            actions.sendKeys("4").perform();
            Thread.sleep(1000);

        } else {
            System.out.println("IOS Code will be written here");
        }

        return this;
    }

    @Step("Wait To Pass Nafath Page")
    public OtpPage WaitToPassNafathPage() throws InterruptedException {
        utils.waitForElementToDisappear(driver,OpenNafath_Btn,65);
//        Instant start = Instant.now();
//        Thread.sleep(3000);
//        boolean eleStatus;
//        try {
//            System.out.println("Trying to search for Nafath btn ");
//            eleStatus = driver.getDriver().findElement(OpenNafath_Btn).isDisplayed();
//        } catch (Exception e) {
//            eleStatus = false;
//        }
//        if (eleStatus) {
//            System.out.println("Now we are waiting to pass Nafath Scr");
//            utils.waitForElementToDisappear(driver,OpenNafath_Btn,55);
////            Thread.sleep(56000);
//        } else {
//            System.out.println("The User not in nafath scr");
//        }
//        Instant stop = Instant.now();
//        Duration d = Duration.between(start, stop);
//        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
//        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
        return this;
    }

    @Step("Verify that mobile number is updated")
    public OtpPage verifyUpdateMobileNumber() throws InterruptedException {
        driver.element().verifyThat(feedbackSheet_Txt).text().isEqualTo("Your account has been updated with the new mobile number.");
        driver.element().click(ok_BTN);
        return this;
    }
    // Proceed with the new mobile number
    @Step("Arb user proceed with new mobile number")
    public OtpPage ProceedWithNewMobileNo() throws InterruptedException {
            driver.element().verifyThat(ProceedWithNewMobileNo_Btn).exists().perform();
            driver.element().click(ProceedWithNewMobileNo_Btn);
            ReportManager.LogResult("micPass", "Arb user proceed with new mobile number", "proceed with mobile number clicked Successfully");

        return this;
    }

    // Validate user go to nafath screen
    @Step("Validate user go to nafath screen")
    public OtpPage ValidateUserProceedToNafathScr() throws InterruptedException {
        new PopUps(driver).waitForLoaderToDisappear();
        driver.element().verifyThat(OpenNafath_Btn).exists().perform();
        ReportManager.LogResult("micPass", "Validate user go to nafath screen", "Validated Successfully");

        return this;
    }

    // Check and Proceed with the new mobile number
    @Step("Check if the popup for the new mobile is displayed and proceed with the new mobile number")
    public OtpPage CheckTheMobileNumberAndProceed() throws InterruptedException {
        Thread.sleep(6000);
        boolean eleStatusProceedWithNewMobile;
        boolean eleStatusConfirmMinor;
        try {
            eleStatusProceedWithNewMobile = driver.getDriver().findElement(ProceedWithNewMobileNo_Btn).isDisplayed();
        } catch (Exception e) {
            eleStatusProceedWithNewMobile = false;
        }
        try {
            eleStatusConfirmMinor = driver.getDriver().findElement(confirmMinor).isDisplayed();
        } catch (Exception e) {
            eleStatusConfirmMinor = false;
        }
        if (eleStatusProceedWithNewMobile) {
            driver.element().click(ProceedWithNewMobileNo_Btn);
            boolean okStatus;
            try {
                Thread.sleep(3000);
                okStatus = driver.getDriver().findElement(ok_BTN).isDisplayed();
            } catch (Exception e) {
                okStatus = false;
            }
            if (okStatus) {
                driver.element().click(ok_BTN);
            }
            WaitToPassNafathPage();
        } else if (eleStatusConfirmMinor) {
            driver.element().click(confirmMinor);
        }
        ReportManager.LogResult("micPass", "Check if the popup for the new mobile is displayed and proceed with the new mobile number", "Checked Successfully");
        return this;
    }


    // Proceed with the registered mobile number
    @Step("Arb user proceed with new mobile number")
    public OtpPage ProceedWithRegisteredMobileNo() throws InterruptedException {
        Thread.sleep(2000);
            driver.element().verifyThat(ChangeToBankMobileNo_Btn).exists().perform();
            driver.element().click(ChangeToBankMobileNo_Btn);
            ReportManager.LogResult("micPass", "Arb user proceed with new mobile number", "proceed with mobile number clicked Successfully");
        return this;
    }

    //    public  OtpPage Try (By ELement,String sheetName, String CloName,String ID) throws InterruptedException {
//        Thread.sleep(2000);
//        if (device.equalsIgnoreCase("Android")) {
//
//            boolean txtStatus;
//            try {
//                Thread.sleep(4000);
//                txtStatus = driver.getDriver().findElement(ELement).isDisplayed();
//            } catch (Exception e) {
//                txtStatus = false;
//            }
//            if (txtStatus) {
//                StoreValue(FullPathUPMData, sheetName, CloName, ID);
//                System.out.println("Set the ID with Used status");
//
//                for (int i = 0; i < 15; i++) {
//                    System.out.println("Current i Value - " + i);
//                    Thread.sleep(500);
//                    System.out.println("Click "+i +" back");
//                    driver.getDriver().navigate().back();
//
//                }
////                System.out.println("Click first back");
////                driver.getDriver().navigate().back();
////                System.out.println("Click second back");
//                UPM_Flag = true;
//                System.out.println("set UPM-Flag to True " + UPM_Flag);
//            } else {
//                UPM_Flag = false;
//                System.out.println("set UPM-Flag to False " + UPM_Flag);
//            }
//
//            ReportManager.LogResult("micPass", "Check if the user have account take the next ID", "checked Successfully");
//        } else {
//            System.out.println("IOS Code will be written here");
//        }
//        return this;
//
//}
    // Check if the user have account take the next ID
    @Step("Check if the user have account take the next ID")
    public OtpPage checkIfUserOnboarded(String Path, String sheetName, String CloName, String ID) throws InterruptedException {
        Thread.sleep(2000);
        boolean txtStatus;
        try {
            Thread.sleep(4000);
            txtStatus = driver.getDriver().findElement(haveAccount_TXT).isDisplayed();
        } catch (Exception e) {
            txtStatus = false;
        }
        if (txtStatus) {
            StoreValue(Path, sheetName, CloName, ID);
            System.out.println("Set the ID with Used status");
            driver.getDriver().navigate().back();
            System.out.println("Click first back");
            driver.getDriver().navigate().back();
            System.out.println("Click second back");
            UPM_Flag = true;
            System.out.println("set UPM-Flag to True : " + UPM_Flag);
        } else {
            UPM_Flag = false;
            System.out.println("set UPM-Flag to False : " + UPM_Flag);
        }
        ReportManager.LogResult("micPass", "Check if the user have account take the next ID", "checked Successfully");
        return this;
    }

    @Step("Check if the user have account take the next ID")
    public OtpPage clickConfirmMinor_btn() {
        driver.touch().tap(confirmMinor);
        return this;
    }
}
