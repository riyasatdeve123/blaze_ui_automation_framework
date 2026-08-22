package Com_Book_Flight;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Book_Flight {
	
	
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


	public WebElement getChoose_This_flight_btn() {
		return Choose_This_flight_btn;
	}


	public WebElement getName_txtbx() {
		return name_txtbx;
	}


	public WebElement getAddress_txtbx() {
		return Address_txtbx;
	}


	public WebElement getCity_txtbx() {
		return City_txtbx;
	}


	public WebElement getState_txtbx() {
		return state_txtbx;
	}


	public WebElement getZipCode_txtbx() {
		return zipCode_txtbx;
	}


	public WebElement getCreditCardNumber_txtbx() {
		return creditCardNumber_txtbx;
	}


	public WebElement getCreditCardMonth_txtbx() {
		return creditCardMonth_txtbx;
	}


	public WebElement getCreditCardYear_txtbx() {
		return creditCardYear_txtbx;
	}


	public WebElement getNameOnCard_txtbx() {
		return nameOnCard_txtbx;
	}


	public WebElement getRememberMe_checkbx() {
		return rememberMe_checkbx;
	}


	public WebElement getPurchase_Flight() {
		return Purchase_Flight;
	}


	@FindBy(how = How.XPATH, using = "//a[normalize-space()='Travel The World']")
	private WebElement Travel_The_World_Link;
	
	
	@FindBy(how = How.XPATH, using = "//a[normalize-space()='home']")
	private WebElement home_Link;
	
	
	@FindBy(how = How.XPATH, using = "//input[@value='Find Flights']")
	private WebElement Find_Flights_btn;
	
	
	@FindBy(how = How.XPATH, using = "(//input[@value='Choose This Flight'])[1]")
	private WebElement Choose_This_flight_btn;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='inputName']")
	private WebElement name_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='address']")
	private WebElement Address_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='city']")
	private WebElement City_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='state']")
	private WebElement state_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='zipCode']")
	private WebElement zipCode_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='creditCardNumber']")
	private WebElement creditCardNumber_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='creditCardMonth']")
	private WebElement creditCardMonth_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='creditCardYear']")
	private WebElement creditCardYear_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='nameOnCard']")
	private WebElement nameOnCard_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='rememberMe']")
	private WebElement rememberMe_checkbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@value='Purchase Flight']")
	private WebElement Purchase_Flight;
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
