package QATesting_selenium.readText;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ReadDisabledElementTest {
	public static String BASE_URL = "https://omayo.blogspot.com/";
	
	public static String DISABLED_BUTTON_XPATH = "//button[@id='but1']";
	public static String TEXT_AREA_XPATH = "//textarea[@id='ta1']";
	
	private WebDriver driver = null;
	private String text = "Hello everyBody this is a text area where i can write freely";
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
	}
	
	// Reading text from a disabled text field Assignment
	@Test
	public void readDisabledButtonText() {
		WebElement button = driver.findElement(By.xpath(DISABLED_BUTTON_XPATH));
		assertFalse(button.isEnabled(), "the button is enabled, it should be disabled");
		
		assertEquals(button.getText(), "Button1");
		System.out.println("The disabled button text : " + button.getText());
	}
	
	// Typing into a text area Assignment
	@Test
	public void typeIntoTextArea() {
		WebElement textArea = driver.findElement(By.xpath(TEXT_AREA_XPATH));
		
		textArea.clear();
		textArea.sendKeys(text);
		textArea.sendKeys(Keys.ENTER);
		
		assertEquals(textArea.getAttribute("value"), text + '\n');
	}
	
	@AfterClass
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
	
}
