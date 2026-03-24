package SampleAuto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class First_Demo {

	public static void main(String[] args) throws Exception {
		WebDriver driver =new  ChromeDriver();
		//WebDriver driver =new  EdgeDriver();
	 	//ChromeDriver driver=new ChromeDriver();
		//ChromeDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
	 
	 //1.get
	driver.get("https://www.facebook.com/");
	Thread.sleep(2000);
	driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
	Thread.sleep(2000);
	driver.navigate().back();
	Thread.sleep(2000);
	driver.navigate().forward();
	Thread.sleep(2000);
	driver.navigate().refresh();
	
	
	
	//gettitle
	String title = driver.getTitle();
	System.out.println(title);
	
	//getcurrenturl
	String cutURL = driver.getCurrentUrl();
	System.out.println(cutURL);
	
	//getpagesource
	String pagesou = driver.getPageSource();
	System.out.println(pagesou);
	
	driver.quit();
	//driver.close();
	
	
	
	

	}

}


