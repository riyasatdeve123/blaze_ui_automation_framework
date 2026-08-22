package Com_Book_Flight;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Find_Flight {
	
	
	WebDriver driver;
	
	
	public WebDriver getDriver() {
		return driver;
	}


	public WebElement getTravel_The_World_Link() {
		return Travel_The_World_Link;
	}


	public WebElement getHome_Link() {
		return home_Link;
	}


	public WebElement getFind_Flights_btn() {
		return Find_Flights_btn;
	}


	@FindBy(how = How.XPATH, using = "//a[normalize-space()='Travel The World']")
	private WebElement Travel_The_World_Link;
	
	
	@FindBy(how = How.XPATH, using = "//a[normalize-space()='home']")
	private WebElement home_Link;
	
	
	@FindBy(how = How.XPATH, using = "//input[@value='Find Flights']")
	private WebElement Find_Flights_btn;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
