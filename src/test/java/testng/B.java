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

public class B extends baseClass{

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
	private void Tc3() {
		AdactinLoginPage a1 = new AdactinLoginPage();
		tosendkeys(a1.getTxtpass(), "Abitha1927");
		toclick(a1.getClklogin());
		WebElement ele3 = driver.findElement(By.xpath("//span[text()='Enter Username']"));
		
        String text = ele3.getText();
		
		toassertvalidation(text.contains("Enter Username"));
	}

	@Test
	private void Tc5() {

		System.out.println("Testcase = 4");
	}
	
}
