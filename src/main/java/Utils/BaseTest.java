package Utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import pageObjects.*;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    public static WebDriver driver;
    public static LoginPage loginPage;


    @BeforeClass
    public static LoginPage setUp() {

        final Map<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("profile.credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        chromePrefs.put("profile.password_manager_leak_detection", false);


        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--headless");
        options.addArguments("--start-maximized");
        options.setExperimentalOption("prefs", chromePrefs);
        driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");

        return new LoginPage(driver);
    }

    public void tearDown() {
        if(driver != null)
            driver.quit();
    }



        // By cartIcon = By.xpath("//div[@class='shop-menu pull-right']//a[contains(text(),'Cart')]");
        // By blueTopAddToCart = By.xpath("//div[@class='overlay-content'][.//p[text()='Blue Top']]//a");
        // By menTshirtAddToCart = By.xpath("//div[@class='overlay-content'][.//p[text()='Men Tshirt']]//a");
        // By summerWhiteTopPrice = By.xpath("//div[@class='productinfo text-center'][.//p[text()='Summer White Top']]//h2");

    }



