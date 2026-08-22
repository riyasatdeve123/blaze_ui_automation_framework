package Com_LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage {

	WebDriver driver;
	
	
	public WebDriver getDriver() {
		return driver;
	}


	public WebElement getEmail_ID() {
		return Email_ID;
	}


	public WebElement getPaaword_ID() {
		return Paaword_ID;
	}


	public WebElement getRemember_checkBox() {
		return remember_checkBox;
	}


	public WebElement getLogin_btn() {
		return Login_btn;
	}


	@FindBy(how = How.XPATH, using = "//input[@id='email']")
	private WebElement Email_ID;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='password']")
	private WebElement Paaword_ID;
	
	
	@FindBy(how = How.XPATH, using = "//input[@name='remember']")
	private WebElement remember_checkBox;
	
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='Login']")
	private WebElement Login_btn;
	
	
	@FindBy(how = How.XPATH, using = "//a[normalize-space()='home']")
	private WebElement home_link;


	public WebElement getHome_link() {
		return home_link;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
