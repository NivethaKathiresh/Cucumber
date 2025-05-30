package org.insta;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	
	public static void launchTheBrowser() {
     WebDriverManager.chromedriver().setup();
	 driver= new ChromeDriver();
	}
	
	public static void windowMaximize() {
		driver.manage().window().maximize();
	}
	
	public static void launchUrl(String url) {
		driver.get(url);
	}
	
	public static String pageTitle() {
		String title = driver.getTitle();
		return title;
	}
	
	public static String pageUrl() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}
	
	public static void passText(String txt, WebElement ele) {
		ele.sendKeys(txt);
	}
	
	public static void closeEntireBrowser() {
		driver.quit();
	}
	
	public static void clickButton(WebElement ele) {
		ele.click();
	}
	
	public static void screenShot(String imgName) throws IOException {
		TakesScreenshot ts= (TakesScreenshot) driver;
		
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		
		File f=new File("location +imgName.png");
		
		FileUtils.copyFile(screenshot, f);
	}
	
	public static Actions a;
	
	public static void moveTheCursor(WebElement targetWebElement) {
		a= new Actions(driver);
		a.moveToElement(targetWebElement).perform();
	}
	
	public static void dragDrop(WebElement dragWebElement, WebElement dropWebElement) {
		a= new Actions(driver);
		a.dragAndDrop(dragWebElement, dropWebElement);
	}
	
	public static JavascriptExecutor js;
	
	public static void scrollThePage(WebElement tarelement) {
		js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", tarelement);
		}
	
	public static void scroll(WebElement element) {
		js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(false)", element);
	}
	
	public void excelRead(String sheetName, int rowNum, int cellNum) throws IOException {
		File f=new File("excelLocation.xlsx");		
		FileInputStream fis=new FileInputStream(f);		
		Workbook wb=new XSSFWorkbook(fis);		
		Sheet mySheet = wb.getSheet("Datas");		
		Row r = mySheet.getRow(rowNum);
		Cell c = r.getCell(cellNum);
		int cellType = c.getCellType();
		
		String value=" ";				
				if (cellType == 1) {
					String stringCellValue = c.getStringCellValue();				
				}
				
				else if (DateUtil.isCellDateFormatted(c)) {
					Date dd = c.getDateCellValue();
					SimpleDateFormat s= new SimpleDateFormat("dd-MM-YYYY");
					String format = s.format(dd);
				}
				
				else {
					double numericCellValue = c.getNumericCellValue();
					long l=(long) numericCellValue;
				}
	}
	
	public static void createNewExcel(int rowNum, int cellNum, String newData) throws IOException {
			File f= new File("C:\\Users\\Nivetha\\eclipse-workspace\\MavenSampleProgram\\Excel1\\NewExcel.xlsx");
			Workbook w= new XSSFWorkbook();
			Sheet newSheet = w.createSheet("Data1");
			Row newRow = newSheet.createRow(rowNum);
			Cell newCell = newRow.createCell(cellNum);
			newCell.setCellValue(newData);
			
			FileOutputStream fos= new FileOutputStream(f);
			
			w.write(fos);
		}
	
	public static void createNewRow(int rowNum, int cellNum, String newData) throws IOException {
		File f= new File("C:\\Users\\Nivetha\\eclipse-workspace\\MavenSampleProgram\\Excel1\\NewExcel.xlsx");
		FileInputStream fis=new FileInputStream(f);
		Workbook w= new XSSFWorkbook(fis);
		Sheet s = w.getSheet("Data1");
		Row newRow = s.createRow(rowNum);
		Cell newCell = newRow.createCell(cellNum);
		newCell.setCellValue(newData);		
		FileOutputStream fos= new FileOutputStream(f);		
		w.write(fos);
	}
	
	public static void createNewCell(int rowNum, int cellNum, String newData) throws IOException {
		File f= new File("C:\\Users\\Nivetha\\eclipse-workspace\\MavenSampleProgram\\Excel1\\NewExcel.xlsx");
		FileInputStream fis=new FileInputStream(f);
		Workbook w= new XSSFWorkbook(fis);
		Sheet s = w.getSheet("Data1");
		Row r = s.getRow(rowNum);
		Cell newCell = r.createCell(cellNum);
		newCell.setCellValue(newData);		
		FileOutputStream fos= new FileOutputStream(f);		
		w.write(fos);
	}
	
	public static void updateDataToParticularCell(int rowNum, int cellNum, String existingData, String newData) throws IOException {
		File f= new File("C:\\Users\\Nivetha\\eclipse-workspace\\MavenSampleProgram\\Excel1\\NewExcel.xlsx");
		FileInputStream fis=new FileInputStream(f);
		Workbook w= new XSSFWorkbook(fis);
		Sheet s = w.getSheet("Data1");
		Row r = s.getRow(rowNum);
		Cell c = r.getCell(cellNum);
		String str = c.getStringCellValue();	
		if (str.equals(existingData)) {
			c.setCellValue(newData);
		}
		FileOutputStream fos= new FileOutputStream(f);		
		w.write(fos);
	}
	
	

}
