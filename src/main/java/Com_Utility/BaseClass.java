package Com_Utility;
 
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import io.github.bonigarcia.wdm.WebDriverManager;
 

public class BaseClass {

	    public static WebDriver driver;

	    public static Confiq_Data_Provider confiq;
	    public static Excel_Data_Provider excel;
	    public WebDriverWait wait;


	    @BeforeSuite
	    public void Data_Provider() throws Exception {

	        confiq = new Confiq_Data_Provider();
	        excel = new Excel_Data_Provider();

	        ObjectRepo.initializeReport();

	    }

	   

	    @BeforeMethod
	    public void openbrowser() throws Exception {

	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));
	        driver.get("https://blazedemo.com");
	        driver.manage().window().maximize();
	        ObjectRepo.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	      

	    }
	

	    @AfterMethod(alwaysRun = true)
	    public void tearDown() {

	        if (driver != null) {

	            driver.quit();

	        }

	    }


	   
	    @AfterSuite
	    public void generateReport() {
	        ObjectRepo.finalizeReport();

	    }

	}







 
 
 