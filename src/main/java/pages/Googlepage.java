package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Googlepage {
	WebDriver driver;
	@Test
	public void test() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://google.com/");
		driver.findElement(By.id("APjFqb")).sendKeys("testing");
		Thread.sleep(1000);
		driver.close();
	}
}
