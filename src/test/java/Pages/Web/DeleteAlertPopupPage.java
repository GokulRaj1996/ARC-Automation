package Pages.Web;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class DeleteAlertPopupPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public DeleteAlertPopupPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By confirmDeletePopup = By.id("alerts-submit-delete-dialog-button");
    private final By closeDeletePopup = By.id("alerts-close-delete-dialog-button");
    private final By cancelDeletePopup = By.id("alerts-cancel-delete-dialog-button");
    private final By titleDeletePopup = By.xpath("//button[@id='alerts-close-delete-dialog-button']/parent::div//p[1]");
    private final By textMsgDeletePopup = By.xpath("//button[@id='alerts-close-delete-dialog-button']/parent::div//p[2]");

    public void validateDeletePopup(){
        validateElement(confirmDeletePopup,"Confirm Button Is visible -");
        validateElement(closeDeletePopup,"Close Button Is visible -");
        validateElement(cancelDeletePopup,"Cancel Button Is visible -");
        validateElement(titleDeletePopup,"Delete alerts Title Is visible -");
        validateElement(textMsgDeletePopup,"Delete alerts Text msg Is visible -");
        validateElementClickable(confirmDeletePopup,"Confirm Button Is Clickable -");
        validateElementClickable(closeDeletePopup,"Close Button Is Clickable -");
        validateElementClickable(cancelDeletePopup,"Cancel Button Is Clickable -");
    }

    public void validateTextMsgOnDeletePopup(String msg){
        validateElementText(driver.element().getText(textMsgDeletePopup),msg, "Delete alter popup text msg matched.");
    }

    public void deleteAlert(){
        webClick(confirmDeletePopup);
    }
}
