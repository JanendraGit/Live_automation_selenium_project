package Register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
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

        Assert.assertTrue(webDriver.findElement(By.linkText("Logout")).isDisplayed());
        String expected = "Your Account Has Been Created!";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@id='content']//h1")).getText(), expected);

        String expectedProperDetailsOne = "Congratulations! Your new account has been successfully created!";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@id='content']//p[1]")).getText(), expectedProperDetailsOne);
        String expectedProperDetailsTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@id='content']//p[2]")).getText(), expectedProperDetailsTwo);
        String expectedProperDetailsThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@id='content']//p[3]")).getText(), expectedProperDetailsThree);
        String expectedProperDetailsFour = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";
        Assert.assertEquals(webDriver.findElement(By.xpath("//div[@id='content']//p[4]")).getText(), expectedProperDetailsFour);

        webDriver.findElement(By.xpath("//a[@class='btn btn-primary']")).click();

        String expectedProperDetailAccount = "My Account";
        Assert.assertEquals(webDriver.findElement(By.xpath("//h2[normalize-space()='My Account']")).getText(), expectedProperDetailAccount);
        webDriver.quit();
    }
}
