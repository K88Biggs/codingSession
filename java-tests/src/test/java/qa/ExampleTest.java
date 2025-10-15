package qa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class ExampleTest {
  @Test
  public void loads() {
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://example.org");
      assertTrue(driver.getTitle().contains("Example"));
    } finally {
      driver.quit();
    }
  }
}
