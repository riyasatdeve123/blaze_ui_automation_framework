package Book_Flight_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Com_Book_Flight.Find_Flight;
import Com_Utility.BaseClass;
import Com_Utility.Liabrary;
import Com_Utility.ObjectRepo;

public class Find_Flight_Test extends BaseClass{

	
	
	@Test
	public void Find_Flights() throws Exception {
	
	
		Find_Flight  ff = PageFactory.initElements(driver, Find_Flight.class);
	
		
		ObjectRepo.startTestAndLog_1_SS("FindFlight_TC_01", "Verify that user Click On departure city dropdown and select value", () ->{
		WebElement fromCity = driver.findElement(By.name("fromPort"));
		Select select = new Select(fromCity);
		select.selectByVisibleText("Boston");
		});
		Thread.sleep(1000);
	
		
		
		ObjectRepo.startTestAndLog_1_SS("FindFlight_TC_02", "Verify that user Click On destination city dropdown and select value", () ->{
		WebElement fromCity = driver.findElement(By.name("toPort"));
		Select select1 = new Select(fromCity);
		select1.selectByVisibleText("London");
		});
		Thread.sleep(1000);
		
		
		
		ObjectRepo.startTestAndLog_1_SS("FindFlight_TC_03", "Verify that user Click On Find Flights btn", () ->{
		Liabrary.custom_click(ff.getFind_Flights_btn(), "click on home link");
		});
		Thread.sleep(1000);
		
	
	
	
	
	}
	
	
}
