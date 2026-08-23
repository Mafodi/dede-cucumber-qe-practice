package base.hooks;

import drivermanagers.IOSDriverManager;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.Before;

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

}
