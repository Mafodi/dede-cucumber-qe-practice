package healthcheck;

import drivermanagers.AndroidDriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.junit.Test;
import org.testng.Assert;

public class AndroidDriverHealthTest extends AndroidDriverManager {

    @Test
    public void testDriverLaunch() {
        AndroidDriver driver = getAndroidDriver();

        System.out.println("Android Session ID: " + driver.getSessionId());
        Assert.assertNotNull(driver);
    }

}
