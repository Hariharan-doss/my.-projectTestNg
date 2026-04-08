package org.baseClass;


	
	import java.awt.AWTException;
	import java.awt.Robot;
	import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;


    
	public  class baseClass {
		
		public static	WebDriver driver;
		public static  Actions a;
		public static   Robot r;
		public static  Alert b;
		public static File des;
		
	public static void tolaunchbrowser() {

		 driver = new ChromeDriver();	
	}
		
	public static void togiveurl(String url) {
	    driver.get(url);
	}	
	public static void tomaxi() {
	    driver.manage().window().maximize();;
		}
		
	public static void tosendkeys(WebElement element, String input) {
	    element.sendKeys(input);
	}

	public static void toclick(WebElement element) {
	    element.click();   
	}
	
	public static void toquite() {
		driver.quit();
	}

	public static void torightclick(WebElement element) {
		 a = new Actions(driver);
	     a.contextClick(element).perform();
	}

	public static void tomoveelmt(WebElement element) {
		 a = new Actions(driver);
		 a.moveToElement(element).perform();
	}
	public static void todrag(WebElement element, WebElement element2) {
		a = new Actions(driver);
		a.dragAndDrop(element, element2).perform();
	}
	public static void toclkhold(WebElement element) {
		a = new Actions(driver);
		a.clickAndHold(element).perform();
	}
	public static void todoubleclk(WebElement element) {
		a = new Actions(driver);
		a.doubleClick(element).perform();
		
	}
	public static void toclkenter() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

	public static  void toclktab() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
	}
	  
	public static void toclkshift() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_SHIFT);
		r.keyRelease(KeyEvent.VK_SHIFT);
	}

	public static void toclkescape() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_ESCAPE);
		r.keyRelease(KeyEvent.VK_ESCAPE);
	}

	public static void toclkcaps() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_CAPS_LOCK);
		r.keyRelease(KeyEvent.VK_CAPS_LOCK);
	}

	public static void toup() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
	}
	public static void torefresh() {
	  driver.navigate().refresh();
	}

	public static void todown() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
	}

	public static void toacceptalrt() {

	 b = driver.switchTo().alert();
	 b.accept();

	}
	public static void todeclinealrt() {
		  b = driver.switchTo().alert();
		  b.dismiss();
	}
	public static void topromptalrt(String input) {
		b = driver.switchTo().alert();
		b.sendKeys(input);

	}
	public static void toscreenshot(String element) throws IOException {
		
     TakesScreenshot t = (TakesScreenshot)driver;
     File fileas = t.getScreenshotAs(OutputType.FILE);
     
     des = new File(element);
    FileUtils.copyFile(fileas, des);
		
	}
	
	public static String toreadexcel(int r, int c) throws IOException {
	 File fi = new File("C:\\Users\\HARI HARAN\\eclipse-workspace\\testMaven\\testData\\Data driven.xlsx");
	 FileInputStream fin = new FileInputStream(fi);
	 Workbook wr = new XSSFWorkbook(fin);
	 Sheet sl = wr.getSheet("testdata");
	 Row rl = sl.getRow(r);
	 Cell cl = rl.getCell(c);
	 int cell = cl.getCellType();
	 
	 String value = null;
	 if (cell ==1) {
		 value = cl.getStringCellValue();
		 
	}
	 
	 else if (DateUtil.isCellDateFormatted(cl)) {
		 Date d = cl.getDateCellValue();
		 SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		 sim.format(d);
		
	}

	 else {
		double num = cl.getNumericCellValue();
		
		long l = (long)num;
		 value = String.valueOf(l);
		 
	}
	 
	 return value;
	 
	}
	 
	public static void toassertvalidation(boolean event) {
		
		Assert.assertTrue(event);
		
 
	}
	

}
