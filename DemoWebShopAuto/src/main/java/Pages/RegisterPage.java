package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterPage {

ChromeDriver driver;

public RegisterPage(ChromeDriver driver) {
this.driver = driver;
}



public void enterPersonalDetails() {

	driver.findElement(By.id("gender-male")).click();
	driver.findElement(By.id("FirstName")).sendKeys("ajay");
	driver.findElement(By.id("LastName")).sendKeys("gonate");
	driver.findElement(By.id("Email")).sendKeys("ajay123@gmail.com");
}

public void enterPassword() {

	driver.findElement(By.id("Password")).sendKeys("123456");
	driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
}

public void clickRegister() {

	driver.findElement(By.id("register-button")).click();
}

public void registration_should_done() {
	
	System.out.println("Registration Successfull"); 
	driver.quit();
	}

}