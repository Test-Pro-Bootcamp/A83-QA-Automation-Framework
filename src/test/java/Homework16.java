import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework16 extends BaseTest{
}
@Test
public void registrationNavigation();
   WebDriver driver = new ChromeDriver();
   String url = "https://qa.koel.app/";

   driver.get(url);

   WebElement registrationLink = driver.findElement(By.cssSelector("href='/registration']"));
   registration.click();

   String currentUrl = driver.getCurrentUrl();
   Assert.assertEquals(currentUrl, "https://koel.app");

   driver.quit();
