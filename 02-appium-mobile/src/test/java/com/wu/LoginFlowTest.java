package com.wu;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.UiAutomator2Options;
import org.testng.annotations.*;
import java.net.URL;
import java.time.Duration;

public class LoginFlowTest {
  private AndroidDriver driver;
  @BeforeClass
  public void setup() throws Exception {
    UiAutomator2Options opts = new UiAutomator2Options()
      .setDeviceName("Android Emulator")
      .setAppPackage("com.example.app") // TODO replace with AUT
      .setAppActivity(".MainActivity");
    driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), opts);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
  }
  @Test
  public void login() {
    driver.findElementByAccessibilityId("login").click();
    // ... add more selectors
    assert driver.getPageSource().contains("Welcome");
  }
  @AfterClass
  public void teardown(){ if (driver != null) driver.quit(); }
}