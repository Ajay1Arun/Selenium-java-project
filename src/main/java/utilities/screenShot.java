package utilities;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.asserts.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class screenShot {

    public static void main(String[] args) throws InterruptedException, IOException {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://onereal.com/");
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Real Brokerage | Real Estate Platform for Agents & Buyers");

        System.out.print(actualTitle);
        TakesScreenshot ts= (TakesScreenshot)driver;
        File source=ts.getScreenshotAs(OutputType.FILE);
        File destination= new File("././screenshots/"+ "screenshot.png");
        FileUtils.copyFile(source,destination);
        Thread.sleep(1000);
        driver.close();

    }

}
