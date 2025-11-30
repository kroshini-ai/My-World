package Rosh;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoScript1 {

	private WebDriver driver;

/*@Before
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void run() {
		driver.navigate().to("https://www.bookmyshow.com");
			}
	@After
	public void terminate() {
		driver.close()*/
		
		@BeforeClass
		public static void setup() {
		System.out.println("Nikitha");
		}
		
		@Test
		public void Testrun() {
			System.out.println("Yogesh");
		}
		@Test
		public void Testrun123() {
		System.out.println("Scooby");
		}
		
		@AfterClass
		public static void terminate() {
			System.out.println("Tanvi");
		}
	}


