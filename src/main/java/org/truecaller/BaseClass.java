package org.truecaller;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public AppiumDriver driver;

    /**
     * Reads the value associated with the provided key from the configuration properties file.
     *
     * This method reads the configuration properties file (config.properties) located in the project's root directory
     * and retrieves the value associated with the provided key. The method is used to fetch test data and configuration
     * information from the properties file for various test cases.
     *
     * @param key The key for which the value needs to be retrieved from the properties file.
     * @return The value associated with the provided key in the properties file.
     * @throws IOException If an error occurs while reading the properties file.
     */

    public String readFromPropFile(String key) throws IOException {
        Properties properties = new Properties();
        FileInputStream inputStream = null;

        inputStream = new FileInputStream(System.getProperty("user.dir")+"/config.properties");
        properties.load(inputStream);
        return properties.getProperty(key);
    }

    /**
     * Test setup method to initialize the Appium driver and DesiredCapabilities.
     *
     * This method sets up the Appium driver with the desired capabilities required for testing the Android application.
     * It reads the necessary configuration properties from the properties file to set the capabilities and initializes
     * the AndroidDriver instance with the specified capabilities. The method is annotated with @BeforeMethod, so it runs
     * before each test method execution.
     *
     * Note: Please ensure that the configuration properties (platformName, deviceName, appPackage, appActivity,
     *       automationName, autoGrantPermissions, autoAcceptAlerts, appiumURL) are properly defined in the config.properties
     *       file and accessible from the project's root directory.
     */

    @BeforeMethod
    public void testSetup() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("platformName", readFromPropFile("platformName"));
            caps.setCapability("deviceName",readFromPropFile("deviceName")); // Replace with your device name
            caps.setCapability("appPackage", readFromPropFile("appPackage")); // Replace with your app's package name
            caps.setCapability("appActivity", readFromPropFile("appActivity")); // Replace with your app's main activity
            caps.setCapability("automationName", readFromPropFile("automationName")); // Use UiAutomator2 driver for Android
            caps.setCapability("autoGrantPermissions", "true");
            caps.setCapability("autoAcceptAlerts", "true");

            // Initialize the Appium driver
            driver = new AndroidDriver(new URL(readFromPropFile("appiumURL")), caps);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Test teardown method to quit the Appium driver after each test method execution.
     *
     * This method is annotated with @AfterMethod, so it runs automatically after the execution of each test method.
     * The purpose of this method is to quit the Appium driver and release any resources associated with it, ensuring a
     * clean environment for each test case and preventing potential interference between test cases.
     */

    @AfterMethod
    public void testTearDown(){
        driver.quit();
    }
}