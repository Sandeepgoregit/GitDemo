package first;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demotest {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		//System.setProperty("webdriver.chrome.driver",
				//"D:/Java/chromedriver-win64/chromedriver-win64/chromedriver.exe");		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com");
		System.out.println("Title="+ driver.getTitle());
		WebElement search =driver.findElement(By.className("gLFyf"));
		//search.sendKeys("selenium");
		search.sendKeys("Selenium with java");
		search.submit();
		//WebElement imagepage= driver.findElement(By.xpath("//*[@id=\"gb\"]/div[1]/div[2]/a"));
		//imagepage.click();
		//Assert.assertEquals("Google Images",driver.getTitle());
		
		//WebElement search =driver.findElement(By.className("gLFyf"));
		//search.sendKeys("selenium");
		
		
	}

}
