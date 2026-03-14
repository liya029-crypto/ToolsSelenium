package pagepkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePageTools {
		WebDriver driver;
		WebDriverWait wait;
		@FindBy(tagName = "a")
	    List<WebElement> links;
		@FindBy(xpath="/html/body/header/nav/div/div/div[3]/div/div[1]/ul/li[3]/a")
		WebElement newWindowlink;
		@FindBy(xpath="/html/body/div[1]/div[1]/div[1]/div/div[2]/div[4]/div[1]/a")
		WebElement clickEnrollNow;
		@FindBy(xpath="//*[@id='message']")
		WebElement enrollMsg;
		//*[@id="first-name"]
		@FindBy(xpath="//*[@id='first-name']")
		WebElement enrollFirstname;
		
		

public HomePageTools(WebDriver driver )
{
	this.driver=driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	PageFactory.initElements(driver,this);
}
public void linkCount() {
    wait.until(ExpectedConditions.visibilityOfAllElements(links));

    System.out.println("Total number of links: " + links.size());

    
}
public void verifyBrokenLinks() {

    for (WebElement link : links) {

        String linkURL = link.getAttribute("href");

        if(linkURL == null || linkURL.isEmpty()) {
            continue;
        }

        try {

            URI ob = new URI(linkURL);
            HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
            con.connect();

            int responseCode = con.getResponseCode();

            if(responseCode >= 400) {
                System.out.println("Broken link: " + linkURL);
            }
            else {
                System.out.println("Successful link: " + linkURL);
            }

        }
        catch(Exception e) {
            System.out.println("Error checking link: " + linkURL);
        }
    }
}
public void verifyURL(String expectedURL) {

    String actualURL = driver.getCurrentUrl();

    if(actualURL.equals(expectedURL)) {
        System.out.println("URL is correct: " + actualURL);
    }
    else {
        System.out.println("URL is incorrect");
        System.out.println("Expected URL: " + expectedURL);
        System.out.println("Actual URL: " + actualURL);
    }
}
public void verifyPageTitle(String expectedTitle) {

    String actualTitle = driver.getTitle();

    if(actualTitle.equals(expectedTitle)) {
        System.out.println("Page title is correct: " + actualTitle);
    }
    else {
        System.out.println("Page title is incorrect");
        System.out.println("Expected: " + expectedTitle);
        System.out.println("Actual: " + actualTitle);
    }
}
public void clickEnroll() {
	clickEnrollNow.click();
}
public void setvalues(String msg,String firstnm) {
	enrollMsg.sendKeys(msg);
	enrollFirstname.sendKeys(firstnm);
	
}
public void clickNewWindow() {
	newWindowlink.click();
	
}
}
    