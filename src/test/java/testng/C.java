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

public class C extends baseClass{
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
	public void Tc4() {
		AdactinLoginPage a1 = new AdactinLoginPage();
		tosendkeys(a1.getTxtuser(), "Abitharavi");
		toclick(a1.getClklogin());
		WebElement ele2 = driver.findElement(By.xpath("//span[text()='Enter Password']"));
		
		String text = ele2.getText();
		
		toassertvalidation(text.contains("Enter Password"));	
		}

	@Test
	public void Tc6() {
		AdactinLoginPage a1 = new AdactinLoginPage();
		
		toclick(a1.getClklogin());
		WebElement ele3 = driver.findElement(By.xpath("//span[text()='Enter Username']"));
		
        String text = ele3.getText();
		
		toassertvalidation(text.contains("Enter Username"));}
	
	
	

}
