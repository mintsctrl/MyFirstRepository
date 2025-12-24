package RegisterUser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterClass {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://automationexercise.com/");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
	System.out.println(driver.getTitle());
	
	String ActualTittle = (driver.getTitle());
	String ExpectedTittle = "Automation Exercise";
	
	if (ActualTittle.equals(ExpectedTittle)) {
		
		System.out.println("Home page is Visible Succesfully");
	}
	else {
		System.out.println("Home Page is Not Visible");
	}
	}

}
