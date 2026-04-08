package testng;

import java.io.IOException;

import org.baseClass.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojo.AdactinLoginPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvider extends baseClass{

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
	
	@Test(dataProvider = "harimala")
	private void testCase1(String user, String pass) {

		AdactinLoginPage a1 = new AdactinLoginPage();
		tosendkeys(a1.getTxtuser(),user);
		tosendkeys(a1.getTxtpass(), pass);
		toclick(a1.getClklogin());
	
		
	}
	@DataProvider(name = "harimala")
	private String[][] dataPro() throws IOException {

		return new String [][] { 
			{toreadexcel(1, 1), toreadexcel(1, 2)}, {toreadexcel(1, 2), toreadexcel(2, 2)}};
	
	}
	
	
	
	
	
	
}
