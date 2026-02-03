package testBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {

    public WebDriver driver;
    public Properties p;

    @BeforeClass
    public void setup() throws IOException {

        //Reading data from config. properties file
        FileReader file = new FileReader(
                "C:\\Users\\pooja\\IdeaProjects\\Amazon\\config.properties"
        );
        p = new Properties();
        p.load(file);

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(p.getProperty("appURL"));
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }

}
