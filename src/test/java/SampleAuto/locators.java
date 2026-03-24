package SampleAuto;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");

	//driver.findElement(By.name("email")).sendKeys("jhyu");
	//driver.findElement(By.id("_R_64qjbjb9pb6amH1_")).sendKeys("kashif");
	//driver.findElement(By.name("pass")).sendKeys("tanweer");
	//driver.findElement(By.className("x9f619 x1n2onr6 x1ja2u2z x78zum5 xdt5ytf x2lah0s x193iq5w x6s0dn4 xz9dl7a x1k70j0n xzueoph xzboxd6 x14l7nz5")).click();
 driver.findElement(By.className("form-control")).sendKeys("kt");
 driver.findElement(By.className("form-check-label")).click();
 //driver.findElement(By.name("start")).click();
 //driver.findElement(By.linkText("Online Trainings")).click();
 driver.findElement(By.partialLinkText("Online Trai")).click();
}



}
