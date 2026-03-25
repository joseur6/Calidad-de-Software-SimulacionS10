package automation;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class miPrimerSimulacion {
	
	private WebDriver driver;
	
	@Before
	public void SetUp() {
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		System.setProperty("webdriver.chrome.driver", "./src/test/resources/Driver/chromedriver.exe");
		driver=new ChromeDriver(co);
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
		
		
	}
	
	
	@Test
	public void miPrimeraPrueba() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		WebElement btnPrevious = driver.findElement(By.id("prev2"));
		WebElement btnNext = driver.findElement(By.id("next2"));
		
		
		if(btnNext.isDisplayed()&&btnNext.isEnabled()) {
			btnNext.click();
			btnPrevious.click();
		}else
			System.out.print("El elemento no esta visible");
			
	}
	
	
	
	@Test
	public void miSegundaPrueba() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement txtGalaxyS6 = wait.until(
	        ExpectedConditions.presenceOfElementLocated(
	            By.linkText("Samsung galaxy s6")
	        )
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block: 'center'});", 
	        txtGalaxyS6
	    );
	    wait.until(ExpectedConditions.elementToBeClickable(txtGalaxyS6));
	    txtGalaxyS6.click();
	    WebElement btnAddToCart = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//a[contains(text(),'Add to cart')]")
	        )
	    );
	    
	    btnAddToCart.click();
	    wait.until(ExpectedConditions.alertIsPresent());
	    driver.switchTo().alert().accept();	    
	}
	

	@Test
	public void miTerceraPrueba() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement btnCart = driver.findElement(By.id("cartur"));
		btnCart.click();
		
		WebElement btnPlaceOrder = driver.findElement(By.xpath("//button[text()='Place Order']"));
		btnPlaceOrder.click();
		
		WebElement txtNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
		txtNombre.sendKeys("Juan Ramirez");	
		
		WebElement txtCountry = driver.findElement(By.id("city"));
		txtCountry.sendKeys("Costa Rica");
		
		WebElement txtCity = driver.findElement(By.id("country"));
		txtCity.sendKeys("Cartago");
		
		WebElement txtCard = driver.findElement(By.id("card"));
		txtCard.sendKeys("123456789");
		
		WebElement txtMonth = driver.findElement(By.id("month"));
		txtMonth.sendKeys("05");
		
		WebElement txtYear = driver.findElement(By.id("year"));
		txtYear.sendKeys("2030");
		
		WebElement btnPurchase = driver.findElement(By.xpath("//button[text()='Purchase']"));
		btnPurchase.click();
	}
	

	
	@Test
	public void miCuartaPrueba() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement btnAboutUs = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("About us")));
		btnAboutUs.click();
		WebElement btnPlay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-video")));
		btnPlay.click();	
	}
	*/
	
	
	@Test
	public void miQuintaPrueba() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement btnContact = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Contact")));
	    btnContact.click();

	    WebElement txtEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-email")));
	    txtEmail.sendKeys("info@example.com");

	    WebElement txtName = driver.findElement(By.id("recipient-name"));
	    txtName.sendKeys("Juan");

	    WebElement txtMessage = driver.findElement(By.id("message-text"));
	    txtMessage.sendKeys("Quiero mas informacion");

	    WebElement btnSendMessage = driver.findElement(By.xpath("//button[text()='Send message']"));
	    btnSendMessage.click();
	    wait.until(ExpectedConditions.alertIsPresent());
	    driver.switchTo().alert().accept();
	}
	
	
	
	@Test
	public void miSextaPrueba() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement btnSignUp = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign up")));
		btnSignUp.click();
		
		WebElement txtUsername = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
		txtUsername.sendKeys("Juan1234");
		
		WebElement txtPassword = driver.findElement(By.id("sign-password"));
		txtPassword.sendKeys("Pass1234");
		
		WebElement btnRegistrar = driver.findElement(By.xpath("//button[text()='Sign up']"));
		btnRegistrar.click();
		wait.until(ExpectedConditions.alertIsPresent());
	    driver.switchTo().alert().accept();
	}
	
	
	
	@After
	public void after() {
		
	}
	

}
