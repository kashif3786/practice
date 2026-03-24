package SampleAuto;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.switchTo().newWindow(WindowType.TAB);	
	@Nullable
		String aa = driver.getCurrentUrl();
		System.out.println(aa);
		@Nullable
		String title = driver.getTitle();
		System.out.println(title);
		@Nullable
		String source = driver.getPageSource();
		//System.out.println(source);
		//driver.navigate();
		driver.get("https://www.amazon.in/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.flipkart.com/");
		//driver.switchTo().newWindow(WindowType.TAB);
		
		
		
		
	}

}
