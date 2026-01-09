package Pages.Superapp.Android;

import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

import java.time.Duration;

public class MyPortfoliosPage {

    SHAFT.GUI.WebDriver driver;

    public MyPortfoliosPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    public MyPortfoliosPage verifySellReasonOtherTxt(){
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(152,745))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(210,726))
                .perform();
        return this;
    }

}
