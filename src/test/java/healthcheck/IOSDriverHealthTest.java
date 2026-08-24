package healthcheck;

import drivermanagers.IOSDriverManager;
import io.appium.java_client.ios.IOSDriver;
import org.junit.Test;
import org.testng.Assert;
import pageobjects.uikitcatalog.ios.DashboardObjects;

import java.net.MalformedURLException;

public class IOSDriverHealthTest extends IOSDriverManager {

    // test if the driver works
    @Test
    public void testDriverLaunch() throws MalformedURLException {
        IOSDriver driver = getIOSDriver();

        System.out.println("Session ID: " + driver.getSessionId());

        driver.quit();
        System.out.println("Session ID After Driver Quit: " + driver.getSessionId());
        Assert.assertNotNull(driver);
    }

}
