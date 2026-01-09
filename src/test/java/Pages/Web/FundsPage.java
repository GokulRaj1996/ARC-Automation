package Pages.Web;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class FundsPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public FundsPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By investButton = By.id("fund-details-invest-button");
    private final By sellButton = By.id("fund-details-sell-button");
    private final By fundName = By.xpath("//button[text()='Investment Fund']/preceding-sibling::p");
    private final By sar_usd = By.xpath("//button[text()='Investment Fund']/../following-sibling::p//span[2]");
    private final By riskLevel = By.xpath("//*[text()='Risk Level']/following-sibling::div/p");
    private final By estimatedOrderValueSAR = By.xpath("//p[text()='Estimated Buy Order value']/following-sibling::p[contains(text(),'SAR')]");
    private final By estimatedOrderValue = By.xpath("//p[text()='Estimated Buy Order value']/following-sibling::p");
    private final By amountValue = By.xpath("//label[text()='Amount']/following-sibling::div/div[1]//input");
    private final By minusButton = By.xpath("//label[text()='Amount']/following-sibling::div/button[1]");
    private final By plusButton = By.xpath("//label[text()='Amount']/following-sibling::div/button[2]");
    private final By lessSubscriptionErrorMessage = By.xpath("//p[text()='Subscription amount is less than Minimum subscription required as per Fund T&C']");
    private final By investmentFundButton = By.xpath("//button[text()='Investment Funds']");
    private final By investmentFundDetails = By.xpath("(//div[starts-with(@id,'product')])[1]//p");

    public void validateFundView(){
        validateElement(investButton,"Invest Button Prsent- ");
        validateElement(sellButton,"Sell Button Prsent- ");
        validateElementClickable(investButton,"Invest Button Clickable- ");
        validateElementClickable(sellButton,"Sell Button Clickable- ");
    }
    public void clickFirstFund(String fundId){


        webClick(By.xpath("//div[@id='product-"+fundId+"-button']"));
        if (driver.element().isElementDisplayed(investButton)) {
            ReportManager.LogResult("micPass", "Click on First Fund", "First Fund Clicked Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on First Fund", "Error in First Fund click");
        }
    }

    public void clickInvestButton(){
        webClick(investButton);
        ReportManager.LogResult("micPass", "Click on Invest button.", "Click on Invest button Sucessfully");
    }

    public void clickSellButton(){
        webClick(sellButton);
    }

    public void verifyFundDetails(){
        validateElement(fundName,"fundName");
        validateElement(sar_usd,"sar_usd");
        validateElement(riskLevel,"riskLevel");
        validateElement(By.xpath("(//*[text()='Minimum Subscription']/following-sibling::p)[1]"),"Minimum Subscription");
        validateElement(By.xpath("(//*[text()='Subscription Fee']/following-sibling::p)[1]"),"Subscription Fee");
        validateElement(By.xpath("(//*[text()='Evaluation']/following-sibling::p)[1]"),"Evaluation");
        validateElement(By.xpath("(//*[text()='Change since inception']/following-sibling::p)[1]"),"Change since inception");

    }

    public void verifyInvestmentFundDetails(){
        boolean flag = false,flag1 = false,flag2= false;
        validateElement(fundName,"fundName");
        validateElement(sar_usd,"sar_usd");
        validateElement(estimatedOrderValueSAR,"estimatedOrderValue");
        flag1=verifyAmount();
if(driver.element().getText(estimatedOrderValue).split("SAR")[0].trim().split(".")[1].trim().length()>1){
    flag=true;
}
        flag2=verifySubscriptionErrorMessages();
if(flag && flag1&& flag2){
    BaseTest.executionStatus ="Success";
    ReportManager.LogResult("micPass", "verifyInvestmentFundDetails", "verify Sucessfully");

}else{
    ReportManager.LogResult("micFail", "verifyInvestmentFundDetails", "not verify Sucessfully");

}

    }
    private boolean verifyAmount(){
        boolean flag=false;
        webClick(plusButton);
        Double actualAmount=Double.parseDouble(driver.element().getText(amountValue));
        webClick(plusButton);

        Double expectedAmount=Double.parseDouble(driver.element().getText(amountValue));
        if(expectedAmount>actualAmount){

            webClick(minusButton);
            if(Double.parseDouble(driver.element().getText(amountValue))<expectedAmount){
                flag=true;
            }else{
                flag=false;
            }
        }
        return flag;
    }

    public boolean verifySubscriptionErrorMessages(){
        boolean flag=false;
        driver.element().type(amountValue,"9.00");
        if(driver.element().isElementDisplayed(lessSubscriptionErrorMessage)){
            flag=true;
        }
        return flag;

    }

    public void verifyInvestmentFundDetailsOnFundsPage(){
        verifyElement(investmentFundButton);;
        webClick(investmentFundButton);
        List<WebElement> list=driver.getDriver().findElements(investmentFundDetails);

        if(list.size()>4){
            if(list.get(2).getText().contains("%") && (list.get(1).getText().contains("SAR") || list.get(1).getText().contains("USD"))) {
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "verifyInvestmentFundDetailsOnFundsPage", "verify Sucessfully");
            }
            else{
                ReportManager.LogResult("micFail", "verifyInvestmentFundDetailsOnFundsPage", "not verify Sucessfully");

            }
        }else{
            ReportManager.LogResult("micFail", "verifyInvestmentFundDetailsOnFundsPage", "not verify Sucessfully");

        }
    }




}
