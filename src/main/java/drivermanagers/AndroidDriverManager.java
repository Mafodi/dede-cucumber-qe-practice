package drivermanagers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;

import java.net.URL;
import java.util.logging.Logger;

public class AndroidDriverManager {

    private static Logger logger = Logger.getLogger(AndroidDriverManager.class.getName());

    public static AndroidDriver androidDriver;

    public AndroidDriver getAndroidDriver() {
        try {
            if(androidDriver == null) {
                UiAutomator2Options options = new UiAutomator2Options();
                setAndroidDriver(options);
                System.out.println("start driver set up.");

                androidDriver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
                logger.info("Android app launched successfully.");
                logger.info("Driver set up successfully: " + androidDriver);
            }

        } catch(Exception e) {
            logger.info("Unable to load driver. Exception: " + e.getMessage());
        }

        return androidDriver;
    }

    public void setAndroidDriver(UiAutomator2Options options) {

        options.setDeviceName("Pixel 8 Pro");
        options.setPlatformName("Android");
        options.setPlatformVersion("13.0");
        options.setApp("/Users/dede/Documents/automation/test-apps/android/General-Store.apk");
        options.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
        options.setAutoGrantPermissions(true);
        options.setFullReset(true);
    }

}
