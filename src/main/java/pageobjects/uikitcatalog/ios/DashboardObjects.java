package pageobjects.uikitcatalog.ios;

import base.BasePageObjects;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardObjects extends BasePageObjects {

    public DashboardObjects(IOSDriver driver) {
        super(driver);
    }

    // --------------------- locators ---------------------

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"UIKitCatalog\"]")
    WebElement dashboardHeaderLbl;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Activity Indicators\"]")
    WebElement activityIndicators;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Alert Views\"]")
    WebElement alertViews;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Buttons\"]")
    WebElement buttons;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Date Picker\"]")
    WebElement datePicker;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Image View\"]")
    WebElement imageView;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Page Control\"]")
    WebElement pageControl;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Picker View\"]")
    WebElement pickerView;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Progress Views\"]")
    WebElement progressViews;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Search\"]")
    WebElement Search;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Segmented Controls\"]")
    WebElement segmentedControls;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Sliders\"]")
    WebElement sliders;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Stack Views\"]")
    WebElement stackViews;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Steppers\"]")
    WebElement steppers;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Switches\"]")
    WebElement switches;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Text Fields\"]")
    WebElement textFields;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Text View\"]")
    WebElement textView;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Toolbars\"]")
    WebElement toolbars;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Web View\"]")
    WebElement webView;

    // --------------------- getters ---------------------

    public WebElement getDashboardHeaderLbl() {
        return dashboardHeaderLbl;
    }

    public WebElement getActivityIndicators() {
        return activityIndicators;
    }

    public WebElement getAlertViews() {
        return alertViews;
    }

    public WebElement getButtons() {
        return buttons;
    }

    public WebElement getDatePicker() {
        return datePicker;
    }

    public WebElement getImageView() {
        return imageView;
    }

    public WebElement getPageControl() {
        return pageControl;
    }

    public WebElement getPickerView() {
        return pickerView;
    }

    public WebElement getProgressViews() {
        return progressViews;
    }

    public WebElement getSearch() {
        return Search;
    }

    public WebElement getSegmentedControls() {
        return segmentedControls;
    }

    public WebElement getSliders() {
        return sliders;
    }

    public WebElement getStackViews() {
        return stackViews;
    }

    public WebElement getSteppers() {
        return steppers;
    }

    public WebElement getSwitches() {
        return switches;
    }

    public WebElement getTextFields() {
        return textFields;
    }

    public WebElement getTextView() {
        return textView;
    }

    public WebElement getToolbars() {
        return toolbars;
    }

    public WebElement getWebView() {
        return webView;
    }

    // --------------------- actions ---------------------

    public boolean isDashboardDisplayed() {
        return isElementDisplayed(getDashboardHeaderLbl());
    }

    public void clickActivityIndicators() {
        clickElement(getActivityIndicators());
    }

    public void clickAlertViews() {
        clickElement(getAlertViews());
    }

    public void clickButtons() {
        clickElement(getButtons());
    }

    public void clickDatePicker() {
        clickElement(getDatePicker());
    }

    public void clickImageView() {
        clickElement(getImageView());
    }

    public void clickPageControl() {
        clickElement(getPageControl());
    }

    public void clickPickerView() {
        clickElement(getPickerView());
    }

    public void clickProgressViews() {
        clickElement(getProgressViews());
    }

    public void clickSearch() {
        clickElement(getSearch());
    }

    public void clickSegmentedControls() {
        clickElement(getSegmentedControls());
    }

    public void clickSliders() {
        clickElement(getSliders());
    }

    public void clickStackViews() {
        clickElement(getStackViews());
    }

    public void clickSteppers() {
        clickElement(getSteppers());
    }

    public void clickSwitches() {
        clickElement(getSwitches());
    }

    public void clickTextFields() {
        clickElement(getTextFields());
    }

    public void clickTextView() {
        clickElement(getTextView());
    }

    public void clickToolbars() {
        clickElement(getToolbars());
    }

    public void clickWebView() {
        clickElement(getWebView());
    }


}
