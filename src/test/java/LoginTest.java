import org.testng.Assert;
import org.testng.annotations.Test;
import org.truecaller.BaseClass;

import java.io.IOException;

public class LoginTest extends BaseClass {

    /**
     * Test case for logging into the application.
     *
     * This test case performs the login process using the provided phone number
     * and tests whether the login is successful or not.
     *
     * @param : number - The phone number to be used for login.
     * @throws IOException If there is an error reading the configuration properties.
     * @throws InterruptedException If the thread is interrupted during the sleep period.
     */

    @Test
    public void loginApp() throws IOException, InterruptedException {
        PageObject pageObject = new PageObject(driver);
        pageObject.login(readFromPropFile("number"));
        Thread.sleep(3000);
        Assert.assertEquals(pageObject.verifyLoginSuccess(),true,"Couldn't call the provided number");
    }
}
