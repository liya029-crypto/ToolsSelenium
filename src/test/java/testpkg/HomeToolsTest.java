package testpkg;

import org.testng.annotations.Test;

import basepkg.baseTools;

public class HomeToolsTest extends baseTools{
	@Test(priority=1)
	public void verifylinkCount() {
		home.linkCount();
	}
	@Test(priority=2)
		public void verifyBrokenLinks() {
		home.verifyBrokenLinks();
	}
	@Test(priority=3)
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
	
	@Test(priority=4)
	public void verifyPageTitle() {
		home.verifyPageTitle("Tools QA");
	}
	@Test(priority=5)
	public void verifyclickEnroll() {
		home.clickEnroll();
	}
	@Test(priority=6)
	public void verifyclickNewWindow() {
		home.clickNewWindow();
	}
	

}
