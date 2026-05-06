package selenuimPracticeTests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_06_DynamicExcesXpath {
	@Test
	void DynamicXpath() {
		
	
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		
		driver.findElement(By.xpath("//label[normalize-space()='First Name']/following-sibling::input[1]")).sendKeys("RandomName");
		
		driver.findElement(By.xpath("//label[normalize-space()='Last Name']/following-sibling::input[1]")).sendKeys("RandomLastName");
		
		driver.findElement(By.xpath("//label[normalize-space()='email']/following-sibling::input[1]")).sendKeys("RandomEmail");
		
		
	}
		
}
