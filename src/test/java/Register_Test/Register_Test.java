package Register_Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import Com_LoginPage.LoginPage;
import Com_Register.RegisterPage;
import Com_Utility.BaseClass;
import Com_Utility.Liabrary;
import Com_Utility.ObjectRepo;


public class Register_Test extends BaseClass {
	
	
	@Test
	public void Register_New_User() throws Exception {
	
	
		RegisterPage  rp = PageFactory.initElements(driver, RegisterPage.class);
		LoginPage  lp = PageFactory.initElements(driver, LoginPage.class);
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_01", "Verify that user Click On Home link", () ->{
		Liabrary.custom_click(lp.getHome_link(), "click on home link");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_02", "Verify that user Click On register link", () ->{
		Liabrary.custom_click(rp.getRegister_Link(), "click on register link");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_03", "Verify that user send name in txtbox", () ->{
		Liabrary.custom_Sendkeys(rp.getName_txtbx(), excel.getStringdata2("Register_id", 1, 0), "send name");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_04", "Verify that user send company name in txtbox", () ->{
		Liabrary.custom_Sendkeys(rp.getCompany_txtbx(), excel.getStringdata2("Register_id", 1, 1), "send company");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_05", "Verify that user send Email id in txtbox", () ->{
		Liabrary.custom_Sendkeys(rp.getEmail_txtbx(), excel.getStringdata2("Register_id", 1, 2), "send Email id");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_06", "Verify that user send password in txtbox", () ->{
		Liabrary.custom_Sendkeys(rp.getPassword_txtbx(), excel.getStringdata2("Register_id", 1, 3), "send password");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_07", "Verify that user send confirm password in txtbox", () ->{
		Liabrary.custom_Sendkeys(rp.getPassword_confirm_txtbx(), excel.getStringdata2("Register_id", 1, 4), "send confirm password");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Register_TC_08", "Verify that user Click On register btn", () ->{
		Liabrary.custom_click(rp.getRegister_btn(), "click on register btn");
		});
		Thread.sleep(1000);
		
		
		
		
		
		
		
	
	}

}
