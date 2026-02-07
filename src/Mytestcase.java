import static org.testng.Assert.assertEquals;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mytestcase {
	WebDriver driver = new ChromeDriver();
	String mywebsite = "https://ae.almosafer.com/en?currency=AED";

	@BeforeTest
	public void mysetup() {
		driver.manage().window().maximize();
		driver.get(mywebsite);

	}

	@Test(priority = 1)
	public void defaultlanguageisenglish() {
		String Actuallang = driver.findElement(By.tagName("html")).getAttribute("lang");
		String Exeptionlang = "en";
		assertEquals(Actuallang, Exeptionlang);

	}

	@Test(priority = 2)
	public void defaultcurrancysar() {
		String actualCurrency = driver.findElement(By.cssSelector("[data-testid='Header__CurrencySelector']"))
				.getText();

		String expectedCurrency = "SAR";

		assertEquals(actualCurrency, expectedCurrency);

	}

	@Test(priority = 3)
	public void checkthenumber() {

		String actualnumber = driver.findElement(By.cssSelector(".__ds__comp.undefined.MuiBox-root.alm-desktop-h0bow9"))
				.getText();
		String Expetionnumber = "+966554400000";
		assertEquals(actualnumber, Expetionnumber);

	}
	
	
		
		
		
	
	
	
	
	
	
	
	
	
	
	

}
