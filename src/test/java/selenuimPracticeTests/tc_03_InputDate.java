package selenuimPracticeTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_03_InputDate {
	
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
		
		WebElement frame2 = driver.findElement(By.xpath("//iframe[@name='registeruser']"));
		
		
		driver.switchTo().frame(frame2);
		
		driver.findElement(By.cssSelector("#ui-datepicker-div")).click();
		
		// select month/year (example)
		
	}

}
