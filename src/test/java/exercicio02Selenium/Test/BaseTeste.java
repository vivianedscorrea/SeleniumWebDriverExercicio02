package exercicio02Selenium.Test;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTeste {

    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected static final String CAMINHO_DRIVER = "src/test/java/exercicio02Selenium/Resource/chromedriver.exe";
    private static final String URL_BASE = "https://duckduckgo.com/";

    @BeforeClass
    public static void iniciar(){
        System.setProperty("webdriver.chrome.driver", CAMINHO_DRIVER);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(URL_BASE);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    @AfterClass
    public static void encerrar(){
        driver.quit();
    }
}
