package hooks;

import drivermanagers.IOSDriverManager;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.net.MalformedURLException;

public class IOSHooks extends IOSDriverManager {

    @Before
    public void setupDriver() {
        try {
            iOSDriver = getIOSDriver();
            System.out.println("IOSHook @Before -> Initialized driver successfully: Session ID:" + (iOSDriver != null ? iOSDriver.getSessionId() : "Null"));
        } catch(Exception e) {
            System.err.println("IOSHook @Before: " + e.getMessage());
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("IOSHooks @After -> Scenario: " + scenario.getName());
        try {
            if(iOSDriver != null) {
                iOSDriver.quit();
            }
        } catch(Exception e) {
            System.err.println("Unable to close driver. Exception: " + e.getMessage());
        }
    }

}
