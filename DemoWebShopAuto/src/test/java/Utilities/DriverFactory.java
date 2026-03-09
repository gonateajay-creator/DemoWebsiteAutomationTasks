package Utilities;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

	public static ChromeDriver driver;
	
	
	public ChromeDriver setup(){
		
		driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		return driver;
	}
}