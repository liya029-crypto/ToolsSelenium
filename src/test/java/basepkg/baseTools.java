package basepkg;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;


import pagepkg.HomePageTools;




public class baseTools {
	public static WebDriver driver;
	public static HomePageTools home;
	@BeforeTest
	public static void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.toolsqa.com/");
		driver.manage().window().maximize();

}
	@BeforeMethod
	public void beforemtd() {
		home=new HomePageTools(driver);
		
	}
	@AfterMethod
	public static String screenshotMethod(WebDriver driver, String screenshotName) throws Exception
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination="./screenshot/"+screenshotName+".jpeg";
		FileHandler.copy(src, new File(destination));
		return destination;
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}
}
