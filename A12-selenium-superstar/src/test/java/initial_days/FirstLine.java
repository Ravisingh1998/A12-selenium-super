package initial_days;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstLine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.swiggy.com/restaurants");
		
		String tittle = driver.getTitle();
		System.out.println(tittle);
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		//System.out.println(driver.getPageSource());
		
	}

}
