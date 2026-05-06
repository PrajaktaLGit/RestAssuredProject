package selenuimPracticeTests;

import java.util.List;

import org.openqa.selenium.*;
 
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_02_frames {
	
	@Test
	void tc_frames()
	{
		//Launch Browser & Open Website
		//Open Chrome
		//Navigate to https://example.com
		//Verify page title
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://vinothqaacademy.com/iframe/");
		
		//switch to frame
		
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@name='employeetable']"));
		
		
		driver.switchTo().frame(frame1);
		
		//element inside frame.
		String name ="Prajakta";
		driver.findElement(By.xpath("//input[@id='nameInput']")).sendKeys(name);
		
		driver.findElement(By.cssSelector("#roleInput")).sendKeys("qA");
		driver.findElement(By.cssSelector("#roleInput")).sendKeys(Keys.TAB);
		
		WebElement emailEle = driver.findElement(By.cssSelector("#emailInput"));
		
		//USE Javascript to force a click on hidden element
		JavascriptExecutor  js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", emailEle);
		
		js.executeAsyncScript("arguments[0].scrollIntoView(true);", emailEle);
		
		
		emailEle.sendKeys("qA@com");
		
		
		WebElement locEle= driver.findElement(By.cssSelector("#locationInput"));
		Actions action = new Actions(driver);
		
		action.scrollToElement(locEle).perform(); //Scroll to element
		action.contextClick(locEle); //right click
		action.moveToElement(locEle);//Hover over element
		
		action.doubleClick(locEle);//double click
	 
		 
		
		//driver.findElement(By.cssSelector("#emailInput")).sendKeys(Keys.TAB);
		
		
		driver.findElement(By.cssSelector("#locationInput")).sendKeys("Mumbai");
		driver.findElement(By.cssSelector("#locationInput")).sendKeys(Keys.TAB);
		
		driver.findElement(By.cssSelector("#departmentInput")).sendKeys("QA Dept");
		driver.findElement(By.cssSelector("#departmentInput")).sendKeys(Keys.TAB);
		
		driver.findElement(By.cssSelector("#addBtn")).click();
		
		//Verification
		
		List<WebElement> tableRows= driver.findElements(By.xpath("//table[@id='myTable']//td"));
		
		boolean found = false;
		
		for(WebElement row : tableRows)
		{
			
			String rowText = row.getText();
			
			if(rowText.equals(name))
			{
				System.out.println(" found the added row "+row.getText());
				found = true;
				break;
			}
			
		
		}
		if(!found)
		{
			
			System.out.println("text not found");
		}
		
		//alternate
		
		WebElement element = driver.findElement(By.xpath("//table[@id='myTable']//td[text()='"+ name +"']"));
		
		if(element.getText().contains(name))
				{
			
				System.out.println("Found again "+name);
				}
	}

}
