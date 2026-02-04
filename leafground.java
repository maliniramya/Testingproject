package Step;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class leafground {



	WebDriver driver;

	@Given("Open the browser")
	public void open_the_browser() {
		driver= new ChromeDriver();
		driver.navigate().to("https://www.leafground.com/");
		driver.manage().window().maximize();
	}


	@Then("click the Texbox fun")
	public void click_the_texbox_fun() {
		driver.findElement(By.id("menuform:j_idt40")).click();
		driver.findElement(By.id("menuform:m_input")).click();
	}

	@Then("validate the textbox funtioality")
	public void validate_the_textbox_funtioality() {
		driver.findElement(By.id("j_idt88:name")).sendKeys("Rohith");
		driver.findElement(By.id("j_idt88:j_idt91")).sendKeys(" India");
		//check enable or not
		WebElement enable=driver.findElement(By.id("j_idt88:j_idt93"));
		boolean disable=enable.isEnabled();
		System.out.println(disable);
		//clear
		driver.findElement(By.id("j_idt88:j_idt95")).clear();
		//Retrieve the text
		String text=driver.findElement(By.id("j_idt88:j_idt97")).getAttribute("value");
		System.out.println(text);
		//Scroll down
		JavascriptExecutor sd= (JavascriptExecutor) driver;
		sd.executeScript("window.scrollBy(0,500)","");
		//Type email and Tab. Confirm control moved to next element
		WebElement mail=driver.findElement(By.id("j_idt88:j_idt99"));
		mail.sendKeys("malini1234@gmail.com");
		mail.sendKeys(Keys.TAB);
		//Self-introduction
		driver.findElement(By.id("j_idt88:j_idt101")).sendKeys("hiiiiii");
		//Scroll up
		JavascriptExecutor sd1= (JavascriptExecutor) driver;
		sd1.executeScript("window.scrollBy(0,-700)","");

		driver.findElement(By.id("j_idt106:thisform:age")).click();

		driver.findElement(By.id("j_idt106:float-input")).click(); 
	}
}
