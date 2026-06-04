package testBase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class BaseClass {

    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional ("chrome") String br) throws IOException {

        //Loading config.properties

        FileReader file = new FileReader(".//src//test//resources//config.properties");
        p = new Properties();
        p.load(file);


        logger = LogManager.getLogger(this.getClass());

        System.setProperty("webdriver.chrome.driver","C:\\Users\\ankit.verma15\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        switch (br.toLowerCase())
        {
            case "chrome" : driver = new ChromeDriver(); break;
            case "edge" : driver = new EdgeDriver(); break;
            case "firefox" : driver = new FirefoxDriver(); break;
            default:System.out.println("Invalid Browser Name"); return;
        }


        driver.get(p.getProperty("appUrl"));
        driver.manage().window().maximize();


    }

    @AfterMethod
    public void teardown()
    {
        driver.close();
    }
    public String captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "-" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        // Create directory if it doesn't exist
        targetFile.getParentFile().mkdirs();

        // Move the temp file to the desired location
        sourceFile.renameTo(targetFile);

        return targetFilePath;
    }


}
