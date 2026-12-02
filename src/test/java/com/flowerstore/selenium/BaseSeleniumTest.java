package com.flowerstore.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.io.File;
import java.time.Duration;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class BaseSeleniumTest {

    @LocalServerPort
    protected int port;

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        boolean hasChrome = new File("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe").exists()
                || new File("C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe").exists();

        if (hasChrome) {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--no-sandbox", "--disable-gpu", "--disable-dev-shm-usage", "--remote-allow-origins=*");
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);
        } else {
            EdgeOptions options = new EdgeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--no-sandbox", "--disable-gpu", "--disable-dev-shm-usage", "--remote-allow-origins=*");
            options.addArguments("--window-size=1920,1080");
            driver = new EdgeDriver(options);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
        }
    }

    protected String baseUrl() {
        return "http://localhost:" + port;
    }

    protected void open(String path) {
        driver.get(baseUrl() + path);
    }

    protected void loginAsUser() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        emailInput.clear();
        emailInput.sendKeys("user@gmail.com");
        passwordInput.clear();
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();
        wait.until(ExpectedConditions.urlToBe(baseUrl() + "/"));
    }

    protected void loginAsAdmin() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        emailInput.clear();
        emailInput.sendKeys("admin@flowerstore.vn");
        passwordInput.clear();
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("/admin"));
    }

    protected void logout() {
        open("/logout");
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected Object executeJs(String script, Object... args) {
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }
}
