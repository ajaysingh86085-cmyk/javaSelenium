package keyboardActions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateMyntra {

	public static void main(String[] args) throws AWTException {
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.get("https://Myntra.com");
Robot r = new Robot();
//For press the keys.
r.keyPress(KeyEvent.VK_CONTROL);   
r.keyPress(KeyEvent.VK_SHIFT);
r.keyPress(KeyEvent.VK_I);
//For release the keys.
r.keyRelease(KeyEvent.VK_CONTROL);
r.keyRelease(KeyEvent.VK_SHIFT);
r.keyRelease(KeyEvent.VK_I);



	}

}
