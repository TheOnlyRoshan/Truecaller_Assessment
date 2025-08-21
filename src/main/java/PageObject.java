import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.truecaller.BaseClass;

import java.time.Duration;

public class PageObject extends BaseClass {
    AppiumDriver driver;

    public PageObject(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver ,this);
    }

    By btn_continue = By.id("com.truecaller:id/nextButton");
    By btn_cancel = By.id("android:id/button2");
    By txt_numberTextField = By.id("com.truecaller:id/phoneNumberEditText");
    By btn_verifyMyNumber = By.id("com.truecaller:id/nextButton");
    By btn_confirmCorrectNumber = By.id("android:id/button1");
    By btn_agreeAndContinue = By.id("com.truecaller:id/nextButton");
    By lbl_callingYourNumber = By.xpath("//android.widget.TextView[@resource-id='com.truecaller:id/title' and @text='Calling to verify your number']");

    /**
     * Waits for an element identified by the provided By object to become clickable.
     *
     * This method uses WebDriverWait to wait for a specific element to become clickable on the page.
     * The wait timeout is set to 30 seconds. If the element becomes clickable within this time frame, the method
     * will return without any exceptions. If the element does not become clickable within the specified time, a
     * TimeoutException will be thrown, and the method will print the stack trace of the exception.
     *
     * @param by The By object identifying the element to be waited for.
     */

    public void waitForElementToBeClickable(By by) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(by)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void tapElement(By by){
        waitForElementToBeClickable(by);
        driver.findElement(by).click();
    }

    public void clickContinueBtn(){
        tapElement(btn_continue);
    }

    public void clickAgreeAndContinueBtn(){
        tapElement(btn_agreeAndContinue);
    }

    public void clickCancelBtn(){
        tapElement(btn_cancel);
    }

    public void clickVerifyMyNumberBtn(){
        tapElement(btn_verifyMyNumber);
    }
    public void clickConfirmCorrectNumberBtn(){
        tapElement(btn_confirmCorrectNumber);
    }

    public void enterNumber(String number){
        driver.findElement(txt_numberTextField).sendKeys(number);
    }

    public boolean verifyLoginSuccess(){
        try {
            driver.findElement(lbl_callingYourNumber);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Performs the login process with the given phone number.
     *
     * This method simulates the login process in the application using the provided phone number.
     * It clicks on various buttons during the login flow and completes the necessary steps for login.
     *
     * @param number The phone number to use for login.
     */
    public void login(String number) {
        clickContinueBtn();
        clickCancelBtn();
        enterNumber(number);
        clickVerifyMyNumberBtn();
        clickConfirmCorrectNumberBtn();
        clickAgreeAndContinueBtn();
    }
}
