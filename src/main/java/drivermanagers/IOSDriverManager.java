package drivermanagers;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.remote.AutomationName;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.DriverManager;
import java.util.logging.Logger;

public class IOSDriverManager {

    private static Logger logger = Logger.getLogger(IOSDriverManager.class.getName());

    public static IOSDriver iOSDriver;

    public IOSDriver getIOSDriver() throws MalformedURLException {
        try {
            if(iOSDriver == null) {
                XCUITestOptions options = new XCUITestOptions();
                setIOSDriver(options);
                System.out.println("start driver set up");

                iOSDriver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
                logger.info("iOS app launched successfully.");
                logger.info("Driver set up successfully " + iOSDriver);
            }

        } catch(Exception e) {
            logger.info("Unable to load driver. Exception: " + e.getMessage());
        }
        return iOSDriver;
    }

    public void setIOSDriver(XCUITestOptions options) {

        options.setDeviceName("iPhone 17 Pro");
        options.setPlatformName("iOS");
        options.setPlatformVersion("26.1");
        options.setApp("/Users/dede/Documents/automation/test-apps/ios/UIKitCatalog.app");
        options.setAutoDismissAlerts(true);
        options.setFullReset(true);
        options.setAutomationName(AutomationName.IOS_XCUI_TEST);
    }

}
