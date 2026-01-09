package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.Personal_Info;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17398_validate_Functionality_personal_Information extends BaseTest {
    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;
    HomePage homePage;
    Personal_Info personal_info;
    @Test(description="Settings || To validate the functionality of personal Information || Android View")
    public void Edit_Personal_Information() {
        ReportManager = new ReportManager(driver);
        homePage = new HomePage(driver);
        personal_info =new Personal_Info(driver);
        String scriptname = this.getClass().getSimpleName();
        try{
            Report.ReportManager.CreateResultFile("validate_the_functionality_of_personal_Information",scriptname);
        homePage.click_avatar_profile();
        personal_info.Personal_Info();
        personal_info.name();
        personal_info.surname();
        personal_info.CIC();
        personal_info.NID();
        personal_info.NID_Exp();
        personal_info.NID_upto();
        personal_info.email_edit();
        personal_info.validate_email_edit();
        personal_info.click_email_save();
       // personal_info.check_OTP_prompt();
      //  personal_info.back();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "validate_the_functionality_of_personal_Information", "validate_the_functionality_of_personal_Information");
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        }
        catch(Exception e){
            ReportManager.LogResult("micFail", "validate the functionality of personal Information",
                    "Error on validate the functionality of personal Information /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
