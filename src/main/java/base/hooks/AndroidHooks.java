package base.hooks;

import drivermanagers.AndroidDriverManager;
import io.cucumber.java.Before;

public class AndroidHooks extends AndroidDriverManager {

    @Before
    public void setupDriver() {
        try {
            androidDriver = getAndroidDriver();
            System.out.println("AndroidHooks @Before -> Initialized driver successfully. Session Id: " + (androidDriver != null ? androidDriver.getSessionId() : "null"));
        } catch(Exception e) {
            System.err.println("AndroidHooks @Before: " + e.getMessage());
        }
    }

}
