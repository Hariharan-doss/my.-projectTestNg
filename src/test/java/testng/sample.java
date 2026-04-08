package testng;

import org.baseClass.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojo.AdactinLoginPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class sample extends baseClass{
	
	@BeforeClass
	private void beforeruntestcase() {

		tolaunchbrowser();
		tomaxi();
}

	@AfterClass
	private void afterruntestcase() {
		toquite();
	}
	@BeforeMethod
	private void beforeRunEachcase() {
		togiveurl("https://adactinhotelapp.com/");
}
	@AfterMethod
	private void afterRuneachcase() throws InterruptedException {

		Thread.sleep(3000);
}
	
	@Test
	private void Tc1() {
		AdactinLoginPage a1 = new AdactinLoginPage();
		tosendkeys(a1.getTxtuser(), "Abitharavi");
		tosendkeys(a1.getTxtpass(), "Abitha1927");
		toclick(a1.getClklogin());
		WebElement ele1 = driver.findElement(By.xpath("//input[@value='Hello Abitharavi!']"));
		
		String value = ele1.getAttribute("value");
		toassertvalidation(value.equals("Hello Abitharavi!"));

	}
	
	@Test
	public void Tc2() {
		AdactinLoginPage a1 = new AdactinLoginPage();
		tosendkeys(a1.getTxtuser(), "Abitharavi");
		toclick(a1.getClklogin());
		WebElement ele2 = driver.findElement(By.xpath("//span[text()='Enter Password']"));
		
		String text = ele2.getText();
		
		toassertvalidation(text.contains("Enter Password"));	
		}
	
	

}
