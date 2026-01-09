package Pages.Superapp.SanityPages;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class ASA_16884_PartialSell_Functionality_IF {
    Report.ReportManager ReportManager;
    private SHAFT.GUI.WebDriver driver;

    public ASA_16884_PartialSell_Functionality_IF(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

public final static By allPortfolio=By.id("com.alrajhicapital:id/home_portfolios_press");
    public final static By investmentTab= By.id("com.alrajhicapital:id/if_pill");
public final static By portFolioCard=By.id("com.alrajhicapital:id/home_if_portfolio_card_0_portfolio_name");
public final static By addcash=By.id("com.alrajhicapital:id/add_cash");
public final static By withdraw=By.id("com.alrajhicapital:id/withdraw");
public final static By transferFund=By.id("com.alrajhicapital:id/transfer_button");
public final static By investFund=By.id("com.alrajhicapital:id/invest");
public final static By sellFund=By.id("com.alrajhicapital:id/sell");
public final static By switchTransfer=By.id("com.alrajhicapital:id/switch");
public final static By amtInput_sell=By.id("com.alrajhicapital:id/if_amount_input");
public final static By sellReasonDropDown=By.id("com.alrajhicapital:id/if_sell_sell_reason_dropdown");

//TODO: Defect ID: ASA-17742
public ASA_16884_PartialSell_Functionality_IF clcik_AllPortfolio()
{
    try{
        driver.element().click(allPortfolio);

    } catch (Exception e) {
        e.printStackTrace();
    }

    return this;
}



}
