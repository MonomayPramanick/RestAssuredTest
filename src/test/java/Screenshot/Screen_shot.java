package Screenshot;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screen_shot {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.selenium.dev/");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        File target = new File("C:\\Users\\monom\\Downloads\\SeleniumWorkspace-zip (1)\\SeleniumWorkspace\\Rest_Assured\\src\\test\\java\\Screenshot\\screenshot\\selenium.png");

        FileHandler.copy(source, target);

        driver.quit();
    }
}