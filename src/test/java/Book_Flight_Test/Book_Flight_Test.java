package Book_Flight_Test;

import java.sql.DriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import Com_Book_Flight.Book_Flight;
import Com_Book_Flight.Find_Flight;
import Com_Utility.BaseClass;
import Com_Utility.Liabrary;
import Com_Utility.ObjectRepo;

public class Book_Flight_Test extends BaseClass{
	
	
	@Test
	public void Book_New_Flight() throws Exception {
	
	
		Find_Flight  ff = PageFactory.initElements(driver, Find_Flight.class);
		Book_Flight  bf = PageFactory.initElements(driver, Book_Flight.class);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_01", "Verify that user Click On departure city dropdown and select value", () ->{
		WebElement fromCity = driver.findElement(By.name("fromPort"));
		Select select = new Select(fromCity);
		select.selectByVisibleText("Boston");
		});
		Thread.sleep(1000);
	
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_02", "Verify that user Click On destination city dropdown and select value", () ->{
		WebElement fromCity = driver.findElement(By.name("toPort"));
		Select select1 = new Select(fromCity);
		select1.selectByVisibleText("London");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_03", "Verify that user Click On Find Flights btn", () ->{
		Liabrary.custom_click(ff.getFind_Flights_btn(), "click on Find Flight btn");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_04", "Flights from Paris to Buenos Aires:", () -> {
		WebElement UploadText=driver.findElement(By.xpath("//h3[normalize-space()='Flights from Paris to Buenos Aires:']"));
		String Actual_Text=UploadText.getText();
		System.out.println(Actual_Text);
		String Expected_Text="Flights from Paris to Buenos Aires:";
		Assert.assertEquals(Expected_Text, Actual_Text);});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_04", "Verify that user Click On Choose this Flights btn", () ->{
		Liabrary.custom_click(bf.getChoose_This_flight_btn(), "click on Choose this Flights btn");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_04", "Verify text Your flight from TLV to SFO has been reserved.", () -> {
		WebElement UploadText1=driver.findElement(By.xpath("//h2[normalize-space()='Your flight from TLV to SFO has been reserved.']"));
		String Actual_Text1=UploadText1.getText();
		System.out.println(Actual_Text1);
		String Expected_Text1="Your flight from TLV to SFO has been reserved.";
		Assert.assertEquals(Expected_Text1, Actual_Text1);});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_05", "Verify that user send user name in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getName_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 0), "send name");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_06", "Verify that user send user Address in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getAddress_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 1), "send Address");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_07", "Verify that user send City in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getCity_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 2), "send City");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_08", "Verify that user send state in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getState_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 3), "send State");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_09", "Verify that user send zip code in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getZipCode_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 4), "send zip code");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_10", "Verify that user Click On Card Type dropdown and select value", () ->{
		WebElement fromCity = driver.findElement(By.name("cardType"));
		Select select2 = new Select(fromCity);
		select2.selectByVisibleText("American Express");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_11", "Verify that user send credit card number in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getCreditCardNumber_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 5), "send credit card number");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_12", "Verify that user send month in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getCreditCardMonth_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 6), "send month");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_13", "Verify that user send year in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getCreditCardYear_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 7), "send year");
		});
		Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_14", "Verify that user send name on card in textbox", () ->{
		Liabrary.custom_Sendkeys(bf.getNameOnCard_txtbx(), excel.getStringdata2("Book_New_Flight", 1, 8), "send name on card");
		});
		Thread.sleep(1000);
		
		
		WebElement scroll = driver.findElement(By.xpath("//label[normalize-space()='Remember me']"));
    	JavascriptExecutor jse3= (JavascriptExecutor)driver;
    	jse3.executeScript("arguments[0].scrollIntoView(true);", scroll);
        Thread.sleep(1000);
		
		
		ObjectRepo.startTestAndLog_1_SS("Book_New_Flight_TC_15", "Verify that user Click On purchase Flights btn", () ->{
		Liabrary.custom_click(bf.getPurchase_Flight(), "click on purchase Flights btn");
		});
		Thread.sleep(1000);
		
		
		
		
	
	
	
	}

}
