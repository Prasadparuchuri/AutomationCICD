package tests;



import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.example.LandingPage;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;


public class BaseTest
{
    public WebDriver driver;
    public LandingPage landingPage;
    public WebDriver initializeDriver() throws IOException
    {
        Properties prop=new Properties();
        FileInputStream fis=new FileInputStream(System.getProperty("user.dir")
                +"\\src\\main\\java\\Framework3\\Resources\\GlobalData.properties");
        prop.load(fis);

       // String browserName=prop.getProperty("browser");
        String browserName=System.getProperty("browser")!=null?
                System.getProperty("browser")
                :prop.getProperty("browser");

        if (browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            WebDriverManager.chromedriver().setup();

            if (System.getenv("JENKINS_HOME") != null) {
                options.addArguments("--headless=new");
                options.addArguments("--disable-gpu");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
            }


            if (browserName.contains("headless")) {
                options.addArguments("--headless=new");  // fixed headless argument
            }

            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440, 900));  // fixed Dimension import
        }

        else if(browserName.equalsIgnoreCase("firefox"))
        {
            //firefox
        }
        else if(browserName.equalsIgnoreCase("edge"))
        {
            driver = WebDriverManager.edgedriver().create();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;

    }
    public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException
    {
        String json= FileUtils.readFileToString(new File(filePath),
                StandardCharsets.UTF_8);


        ObjectMapper mapper=new ObjectMapper();
        List<HashMap<String,String>> data=mapper.readValue(
                json,new TypeReference<List<HashMap<String,String>>>() {} );

        return data;
    }

    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {
        TakesScreenshot ts=(TakesScreenshot) driver;
        File source=ts.getScreenshotAs(OutputType.FILE);

        String reportsDir=System.getProperty("user.dir")+"/FrameworkDesign/reports/";
        new File(reportsDir).mkdirs();

        String destinationFile= reportsDir +testCaseName + ".png";
        FileUtils.copyFile(source,new File(destinationFile));

        return "./"+ testCaseName+".png";
    }

    @BeforeMethod(alwaysRun = true)
    public LandingPage launchApplication() throws IOException
    {
        driver = initializeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    @AfterMethod(alwaysRun=true)
    public void tearDown()
    {
        driver.close();
    }
}

