package Stepdefinitions;

import org.openqa.selenium.chrome.ChromeDriver;


import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeSteps {

ChromeDriver driver;
HomePage home;

@Given("user launch browser")
public void user_launch_browser() {

driver = new ChromeDriver();
driver.manage().window().maximize();

home = new HomePage(driver);
}

@When("user navigate to demo web shop home page")
public void user_navigate_to_demo_web_shop_home_page() {

home.navigateHome();
}

@Then("user click on Books")
public void user_click_on_books() {

home.clickBooks();
}

@Then("user click on Computers")
public void user_click_on_computers() {

home.clickComputers();
}

@Then("user click on Electronics")
public void user_click_on_electronics() {

home.clickElectronics();
}

@Then("user click on Apparel and Shoes")
public void user_click_on_apparel_and_shoes() {

home.clickApparel();
}

@Then("user click on Digital downloads")
public void user_click_on_digital_downloads() {

home.clickDownloads();
}

@Then("user click on Jewelry")
public void user_click_on_jewelry() {

home.clickJewelry();
}

@Then("user click on Gift Cards")
public void user_click_on_gift_cards() {

home.clickGiftCards();
}
}