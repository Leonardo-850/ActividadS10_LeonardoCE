package Test;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class miprimerasimulacion {

	private WebDriver driver;
	@Before
	public void StetUp() {
		ChromeOptions co= new ChromeOptions();
		co.addArguments("--remote-allow-origins--*");
		System.getProperty("webdriver.chrome.driver","./src/test/resources/Driver/chromedriver.exe"); 
		driver = new ChromeDriver(co);
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/product_details/2");
	
	}
	@Test
	public void miPrimeraPrueba() {
		
//		WebElement txtYourName = driver.findElement(By.id(name));
//		WebElement txtEmailAddress = driver.findElement(By.id(email));
//		WebElement txtAddReviewHere = driver.findElement(By.id(review));
//		WebElement btnSubmit = driver.findElement(By.id(button-review));
	}	
	
	//WebElementby txtEmailAddress.expad(/html/body/section/div/div/div[1]/div/form/input[2])
	
	@Test
	public void miSegundoTest() {
		
	}
	
	@Test
	public void miTercerTest() {
		
	}
	
	@Test
	public void miCuartoTest() {
		
	}
	
	@Test
	public void miQuintoTest() {
		
	}
	
	@Test
	public void miSextoTest() {
		
	}

	
	@After
	public void after() {
		//driver.quit();
	}
		
	
}
