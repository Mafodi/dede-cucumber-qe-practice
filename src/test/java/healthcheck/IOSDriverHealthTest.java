package healthcheck;

import drivermanagers.IOSDriverManager;
import io.appium.java_client.ios.IOSDriver;
import org.junit.Test;
import org.testng.Assert;

import java.net.MalformedURLException;

public class IOSDriverHealthTest extends IOSDriverManager {

    // test if the driver works
    @Test
    public void testDriverLaunch() throws MalformedURLException {
        IOSDriver driver = getIOSDriver();

        System.out.println("Session ID: " + driver.getSessionId());
        Assert.assertNotNull(driver);
    }

}
