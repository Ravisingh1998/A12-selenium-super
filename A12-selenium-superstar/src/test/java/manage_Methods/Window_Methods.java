package manage_Methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.swiggy.com/restaurants");
		
		//driver.manage().window().maximize();
		
		//Thread.sleep(1000);
		
		//driver.manage().window().maximize();
		//Thread.sleep(100);
		
		//driver.manage().window().fullscreen();
		//Thread.sleep(1000);
		
		Window win =driver.manage().window();
		win.maximize();
		Thread.sleep(1000);
		win.minimize();
		Thread.sleep(1000);
		win.fullscreen();
		
		Dimension dim =win.getSize();
		System.out.println(dim);
		
		int h = dim.getHeight();
		int w = dim.getWidth();
		
		System.out.println("height is : "+ h);
		System.out.println("width is : "+ h);
		Thread.sleep(300);
		
		Dimension dim2 = new Dimension(1350,800);
		win.setSize(dim2);
		
		Thread.sleep(3000);
		//driver.quit();
				
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
