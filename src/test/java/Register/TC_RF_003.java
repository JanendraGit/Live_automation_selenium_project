package Register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_RF_003 {
    public void verifyRegisteringWithOptionalFields() {
        WebDriver webDriver = new ChromeDriver();
        webDriver.get("https://tutorialsninja.com/demo/");
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(3));

        webDriver.findElement(By.xpath("//span[text()='My Account']")).click();
        webDriver.findElement(By.linkText("Register")).click();
        webDriver.findElement(By.id("input-firstname")).sendKeys("John");
        webDriver.findElement(By.id("input-lastname")).sendKeys("Doe");
        webDriver.findElement(By.id("input-email")).sendKeys(TC_RF_001.generateEmail());
        webDriver.findElement(By.id("input-telephone")).sendKeys("1234567890");
        webDriver.findElement(By.id("input-password")).sendKeys("john123");
        webDriver.findElement(By.id("input-confirm")).sendKeys("john123");
        webDriver.findElement(By.name("agree")).click();
        webDriver.findElement(By.xpath("//input[@value='Continue']")).click();

    }
}
