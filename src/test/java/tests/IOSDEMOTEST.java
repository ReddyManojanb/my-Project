package tests;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.IOSMobileCapabilityType;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;
import java.net.URL;
public class IOSDEMOTEST {
    IOSDriver driver;
    @BeforeClass
    public void setup() throws Exception {
        DesiredCapabilities caps    = new DesiredCapabilities();
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "iOS");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "iPhone 15 Pro");



        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "17.0");



        caps.setCapability(MobileCapabilityType.APP, "/path/to/your.app");
        caps.setCapability("autoAcceptAlerts", true); // Use string key instead of IOSMobileCapabilityType

        driver = new IOSDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
    }
    @Test
    public void testLaunch() {
        System.out.println("App launched successfully!");
    }
    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}