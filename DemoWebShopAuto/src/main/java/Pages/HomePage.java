package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage {

ChromeDriver driver;

// Constructor
public HomePage(ChromeDriver driver) {
    this.driver = driver;
}

// Methods

public void navigateHome() {
    driver.navigate().to("https://demowebshop.tricentis.com/");
    System.out.println("Title = " + driver.getTitle());
}

public void clickBooks() {
    driver.findElement(By.linkText("Books")).click();
    driver.navigate().back();
}

public void clickComputers() {
    driver.findElement(By.linkText("Computers")).click();
    driver.navigate().back();
}

public void clickElectronics() {
    driver.findElement(By.linkText("Electronics")).click();
    driver.navigate().back();
}

public void clickApparel() {
    driver.findElement(By.linkText("Apparel & Shoes")).click();
    driver.navigate().back();
}

public void clickDownloads() {
    driver.findElement(By.linkText("Digital downloads")).click();
    driver.navigate().back();
}

public void clickJewelry() {
    driver.findElement(By.linkText("Jewelry")).click();
    driver.navigate().back();
}

public void clickGiftCards() {
    driver.findElement(By.linkText("Gift Cards")).click();
    driver.navigate().back();
    driver.quit();
}

}