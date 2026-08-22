package Com_Register;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RegisterPage {

	
	WebDriver driver;
	
	
	public WebDriver getDriver() {
		return driver;
	}


	public WebElement getRegister_Link() {
		return Register_Link;
	}


	public WebElement getName_txtbx() {
		return name_txtbx;
	}


	public WebElement getCompany_txtbx() {
		return company_txtbx;
	}


	public WebElement getEmail_txtbx() {
		return email_txtbx;
	}


	public WebElement getPassword_txtbx() {
		return password_txtbx;
	}


	public WebElement getPassword_confirm_txtbx() {
		return password_confirm_txtbx;
	}


	public WebElement getRegister_btn() {
		return Register_btn;
	}


	@FindBy(how = How.XPATH, using = "//a[normalize-space()='Register']")
	private WebElement Register_Link;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='name']")
	private WebElement name_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='company']")
	private WebElement company_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='email']")
	private WebElement email_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='password']")
	private WebElement password_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//input[@id='password-confirm']")
	private WebElement password_confirm_txtbx;
	
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='Register']")
	private WebElement Register_btn;
	
	
	
	
	
}
