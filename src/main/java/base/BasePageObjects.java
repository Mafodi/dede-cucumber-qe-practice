package base;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;


public class BasePageObjects {

    protected IOSDriver driver;
    protected Logger logger = LoggerFactory.getLogger(BasePageObjects.class.getName());
    protected static final String ELEMENT_NOT_FOUND = "iOS element not found...";

    public BasePageObjects(IOSDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // common waits
    protected WebElement waitForElementToBeVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void clickElement(WebElement element) {
        try {
            waitForElementToBeVisible(element).click();
        } catch(NoSuchElementException | TimeoutException | ElementClickInterceptedException e) {
            logger.error("Failed to click " + element + " button/option {}", e.getMessage());
        }
    }

    protected String typeKeys(WebElement element, String keys) {
        try {
            waitForElementToBeVisible(element).sendKeys(keys);
        } catch(NoSuchElementException | TimeoutException e) {
            logger.error(ELEMENT_NOT_FOUND, e);
        }
        return keys;
    }

    protected boolean isElementDisplayed(WebElement element) {
        waitForElementToBeVisible(element);
        try {
            if(element != null && element.isDisplayed()) {
                return element.isDisplayed();
            } else {
                logger.warn(element + " is not displayed or is null.");
                return false;
            }
        } catch(Exception e) {
            logger.error(ELEMENT_NOT_FOUND, e);
            return false;
        }
    }



}
