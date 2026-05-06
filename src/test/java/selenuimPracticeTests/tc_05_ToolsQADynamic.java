package selenuimPracticeTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_05_ToolsQADynamic {
	@Test
	void clickOnLinks() {
		
	
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://demo.guru99.com/test/web-table-element.php#");
		
		driver.manage().window().maximize();
		
		System.out.println(" title of page is "+driver.getTitle());
		//Click on Group B 
		
		driver.findElement(By.xpath("//a[text()='Group B']")).click();
		
		//opens a new tab
		System.out.println(" title of page is "+driver.getTitle());
		
		//click on a link
		
		driver.findElement(By.xpath("//a[normalize-space()='Chennai Petro.']")).click();
		System.out.println(" title of page is "+driver.getTitle());

	}

}
