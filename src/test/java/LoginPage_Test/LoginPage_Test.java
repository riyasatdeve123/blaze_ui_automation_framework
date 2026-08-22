package LoginPage_Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import Com_LoginPage.LoginPage;
import Com_Utility.BaseClass;
import Com_Utility.Liabrary;
import Com_Utility.ObjectRepo;


public class LoginPage_Test extends BaseClass{

	
	
	@Test
	public void Login_ValidUsers() throws Exception {
	
		LoginPage  lp = PageFactory.initElements(driver, LoginPage.class);
	
		
		ObjectRepo.startTestAndLog_1_SS("LoginPage_TC_01", "Verify that user Click On Home link", () ->{
		Liabrary.custom_click(lp.getHome_link(), "click on home link");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("LoginPage_TC_02", "Verify that user send Email id in txtbox", () ->{
		Liabrary.custom_Sendkeys(lp.getEmail_ID(), excel.getStringdata2("Login_id", 1, 0), "send Email id");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("LoginPage_TC_03", "Verify that user send password in txtbox", () ->{
		Liabrary.custom_Sendkeys(lp.getPaaword_ID(), excel.getStringdata2("Login_id", 1, 1), "send password");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("LoginPage_TC_04", "Verify that user Click On Login btn", () ->{
		Liabrary.custom_click(lp.getLogin_btn(), "click on login btn");
		});
		Thread.sleep(1000);
	
	
		
		
		
		
		
	}
	
}
