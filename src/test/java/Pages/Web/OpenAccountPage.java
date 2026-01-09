package Pages.Web;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class OpenAccountPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public OpenAccountPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By clickLetsStartButton = By.id("lets-start-button");
    private final By forgetUsername = By.id("forget-username-nationalId-input");
    private final By forgetMobile = By.id("forget-username-mobile-number-input");
    private final By submit = By.id("forget-username-submit-button");
    private final By loadPdfBtn = By.id("load-pdf-button");
    private final By tncCheckBox = By.id("terms-and-condition-checkBox");
    private final By termsProceed = By.id("terms-and-proceed-button");
    private final By inp_OTP = By.xpath("//p[text()='One-Time Password']/../following-sibling::div//input");



    public OpenAccountPage validateTncPage(){
        sleep(15);
        verifyElement(getPElement("Customer Account Opening Agreement"));
        verifyElement(loadPdfBtn);
        verifyElement(tncCheckBox);
        verifyElement(termsProceed);
        validateElementClickable(loadPdfBtn,"View Tnc button");
        return this;
    }

    public OpenAccountPage acceptTncAndProceed(){
        webClick(tncCheckBox);
        ReportManager.LogResult("micPass", "Tnc checkbox clicked", "Click Successfully");
        webClick(termsProceed);
        ReportManager.LogResult("micPass", "Proceed clicked", "Click Successfully");

        return this;
    }


    public OpenAccountPage validateOpenAccountPage(){
        verifyElement(getPElement("You need to have a KSA bank account"));
        return this;
    }

    public OpenAccountPage setClickLetsStartButton(){
        verifyElement(clickLetsStartButton);;
        webClick(clickLetsStartButton);
        ReportManager.LogResult("micPass", "Click Open an Let’s Start", "Click Successfully");
        return this;
    }

    public OpenAccountPage enterNationalIdAndMobileNo(String nationalId, String mobileNo){
        verifyElement(forgetUsername);
        verifyElement(forgetMobile);
        verifyElement(submit);
        driver.element().typeAppend(forgetUsername,nationalId);
        ReportManager.LogResult("micPass", "Enter National ID", "Type Successfully");

        driver.element().typeAppend(forgetMobile,mobileNo);
        ReportManager.LogResult("micPass", "Enter Mobile No", "Type Successfully");

        webClick(submit);
        ReportManager.LogResult("micPass", "Click Submit", "Click Successfully");
        verifyElement(inp_OTP);
        return this;
    }

   

}
