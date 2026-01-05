package org.example.stepDefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;

import java.util.concurrent.TimeUnit;

public class hooks {
    //declare the Webdriver object on the level of the class
    public static WebDriver driver;
    @Before
    public static void openBrowser()
    {
        System.out.println("open browser");
        //1- bridge between your code and your browser using webdriver manger dependancy
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.navigate().to("https://www.nopcommerce.com/");



    }
    @After
    public static void quitBrowser() throws InterruptedException {
        System.out.println("close driver");
        Thread.sleep(2000);
        driver.quit();
    }
}
