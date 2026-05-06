package selenuimPracticeTests;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
//import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedCondition;

import io.github.bonigarcia.wdm.WebDriverManager;
public class tc_01_SeleniumBasic {

	 	@Test(enabled=true)
		void tc_verifyPageTitle( ) {
			//Launch Browser & Open Website
			//Open Chrome
			//Navigate to https://example.com
			//Verify page title
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://testautomationpractice.blogspot.com/");
			
			String title = driver.getTitle();
			
			System.out.println("Title of page is "+title);
			 Assert.assertEquals(title,"Automation Testing Practice");
				
			 //Screenshot 
			 
			 TakesScreenshot ts =  (TakesScreenshot)driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			 String path = "Screenshots/"+"first"+".png";
			 ///RestAssuredProject/Screenshots
			 try {
				FileUtils.copyFile(src, new File(path));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 //Check the GUI elements
			 
			 WebElement nameEle= driver.findElement(By.xpath("//input[@id='name']"));
			 
			 nameEle.sendKeys("RandomName");
			 //JS executor 
			 
			 JavascriptExecutor js =(JavascriptExecutor)driver;
			 js.executeScript("arguments[0].value='randomName'", nameEle);
			 
			 WebElement emailEle = driver.findElement(By.id("email"));
			 
			 emailEle.sendKeys("RandomEmail.com");
			 
			 //css
			 WebElement phoneEle= driver.findElement(By.cssSelector("#phone"));
			 
			 phoneEle.sendKeys("123455");
			 WebElement addrEle = driver.findElement(By.id("textarea"));
			 
			 addrEle.sendKeys("abbeee sfsfsfsg bbssss");
					 
			 //Check radio buttons
			 WebElement maleEle= driver.findElement(By.cssSelector("#male")) ;
					 maleEle.click();
			 if(maleEle.isSelected())
			 {
				 
				 System.out.println("MAle element selected");
			 }
			 
			 WebElement femaleEle= driver.findElement(By.id("female"));
			 
			 femaleEle.click();
			 if(femaleEle.isSelected())
			 {
				 
				 System.out.println("Now Female element selected");
			 }
			 
			 //Checkbox
			 
			 WebElement sundayEle = driver.findElement(By.xpath("//input[@class='form-check-input' and @value='sunday']"));
			 
			 sundayEle.click();
			 if(sundayEle.isSelected())
			 {
				 
				 System.out.println("sundayEle element selected");
			 }
			 WebElement mondayEle = driver.findElement(By.id("monday"));
			// mondayEle.click();
			 if(mondayEle.isSelected())
			 {
				 
				 System.out.println("mondayEle element selected");
			 }
			 
			//driver.close();
			 
			//dropdown
			 	WebElement countryDropDown = driver.findElement(By.cssSelector("#country"));
			
			 	Select dropdown  = new Select(countryDropDown);
			 	
			 	//select.selectByValue("\r\n"
			// 			+ "        Canada\r\n"
			 //			+ "      ");
			 	
			 	//select.selectByVisibleText("India");
			 	dropdown.selectByValue("canada");
			// select.selectByIndex(4);
			 	
			 WebElement selected=	dropdown.getFirstSelectedOption();
			 WebElement canadaElement = driver.findElement(By.cssSelector("option[value=canada]"));
		    
			 Assert.assertTrue(canadaElement.isSelected());
			 
			 System.out.println("selected is "+selected.getText());
			 //is multiple selection allowed
			System.out.println("multiple"+ dropdown.isMultiple());
			
			//deselect option You may only deselect options of a multi-select
			//dropdown.deselectByValue("canada");
			
			//System.out.println(dropdown.getOptions());
			
			List<WebElement> optionElements= driver.findElements(By.tagName("option"));
			
			List<WebElement> optionList = dropdown.getOptions();
			
			Assert.assertEquals(optionElements,optionList);
			
			
		
		}
	 	
	 	@Test(enabled=false)
		void tc_alerts() {
			
			//Launch Browser & Open Website
			//Open Chrome
			//Navigate to https://example.com
			//Verify page title
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://testautomationpractice.blogspot.com/");
	//alerts
			
			//button[contains(text(),'Simple Alert')]
			WebElement simplealert= driver.findElement(By.id("alertBtn"));
			
			
			simplealert.click();
			
			Alert alert=driver.switchTo().alert();
			
			System.out.println(" alert text is "+alert.getText());
			
			alert.accept();
			
			//Confirmation alert
			
			WebElement confirmAlert = driver.findElement(By.id("confirmBtn"));
			confirmAlert.click();
			
			Alert conAlert = driver.switchTo().alert();
			
			System.out.println(" conAlert text is "+conAlert.getText());
			
			conAlert.dismiss();
			
			//fluent wait 
			Wait<WebDriver> wait = new FluentWait<>(driver)	
					.withTimeout(Duration.ofSeconds(20))
					.pollingEvery(Duration.ofSeconds(2))
					.ignoring(NoSuchElementException.class)
					.ignoring(StaleElementReferenceException.class);
		 
			//	ExpectedCondition<WebElement> conditon=  ExpectedCondition.visibi(By.id("elementid"));
				//WebElement element = wait.until(conditon);
			
			
		}

	 	@Test(enabled=false)
		void tc_newWindow() {
			
			//Launch Browser & Open Website
			//Open Chrome
			//Navigate to https://example.com
			//Verify page title
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://testautomationpractice.blogspot.com/");
				
			//new window
			
			//button[text()='New Tab']
			
			String parentWindpw = driver.getWindowHandle();
			WebElement newTabEle= driver.findElement(By.xpath("//button[text()='New Tab']"));
			newTabEle.click();
			
			Set<String> windowHandles = driver.getWindowHandles();
			for(String handle :windowHandles )
			{
				if(!handle.equals(parentWindpw))
				{
					driver.switchTo().window(handle);
					break;
				}
			}
			
			
			//on new window
			
			//wait for page to load completely
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Career Guidance")));
			
			wait.until(ExpectedConditions.urlContains("pavantestingtools"));
			System.out.println("new tab title is "+driver.getTitle());
			
			//(//a[text()='Home'])[1]
			
			driver.findElement(By.xpath("(//a[text()='Online Training'])[1]")).click();
			
			driver.close();
			
			//back to parent window
			driver.switchTo().window(parentWindpw);
			
			System.out.println("parent window title is "+driver.getTitle());
		}
	 	

	 	@Test(enabled=true)
		void tc_newPopup() {
			
			//Launch Browser & Open Website
			//Open Chrome
			//Navigate to https://example.com
			//Verify page title
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://testautomationpractice.blogspot.com/");
				
			//new window
			
			//button[text()='New Tab']
			
			String parentWindpw = driver.getWindowHandle();
			WebElement newTabEle= driver.findElement(By.id("PopUp"));
			newTabEle.click();
			
			Set<String> windowHandles = driver.getWindowHandles();
			for(String handle :windowHandles )
			{
				if(!handle.equals(parentWindpw))
				{
					driver.switchTo().window(handle);
					break;
				}
			}
			
			
			//on new window
			
			//wait for Popup to load completely
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Career Guidance")));
			
			wait.until(ExpectedConditions.urlContains("pavantestingtools"));
			System.out.println("new tab title is "+driver.getTitle());
			
			//(//a[text()='Home'])[1]
			
			driver.findElement(By.xpath("(//a[text()='Online Training'])[1]")).click();
			
			driver.close();
			
			//back to parent window
			driver.switchTo().window(parentWindpw);
			
			System.out.println("parent window title is "+driver.getTitle());
		}

}
		 
	 	
	 	
 
 
