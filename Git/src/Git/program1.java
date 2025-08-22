package Git;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class program1 {
	public void fbk() {
System.setProperty("webdriver.geckodriver","C:\\Users\\HP\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
	WebDriver driver=new FirefoxDriver();	
	driver.get("https://www.facebook.com");}
}
