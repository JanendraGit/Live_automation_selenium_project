package Register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;


public class TC_RF_004 {
    @Test
    public void verifyRegisteringWithoutFillingFields() {
        WebDriver webDriver = new ChromeDriver();
        webDriver.get("https://tutorialsninja.com/demo/");
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        webDriver.findElement(By.xpath("//span[text()='My Account']")).click();
        webDriver.findElement(By.linkText("Register")).click();
        webDriver.findElement(By.xpath("//input[@value='Continue']")).click();

        String expectedFirstNameWarning = "First Name must be between 1 and 32 characters!";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@class='text-danger']")).getText(), expectedFirstNameWarning);

        String expectedLastNameWarning = "Last Name must be between 1 and 32 characters!";
        Assert.assertEquals(webDriver.findElement(By.xpath("(//div[@class='text-danger'])[2]")).getText(), expectedLastNameWarning);

        String expectedEmailWarning = "E-Mail Address does not appear to be valid!";
        Assert.assertEquals(webDriver.findElement(By.xpath("(//div[@class='text-danger'])[3]")).getText(), expectedEmailWarning);

        String expectedTelephoneWarning = "Telephone must be between 3 and 32 characters!";
        Assert.assertEquals(webDriver.findElement(By.xpath("(//div[@class='text-danger'])[4]")).getText(), expectedTelephoneWarning);

        String expectedPasswordWarning = "Password must be between 4 and 20 characters!";
        Assert.assertEquals(webDriver.findElement(By.xpath("(//div[@class='text-danger'])[5]")).getText(), expectedPasswordWarning);

        String expectedConfirmPasswordWarning = "Warning: You must agree to the Privacy Policy!";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText(), expectedConfirmPasswordWarning);

        webDriver.quit();
    }
}
