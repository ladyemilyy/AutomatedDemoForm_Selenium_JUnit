package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach; // Change to AfterEach
import org.junit.jupiter.api.BeforeEach; // Change to BeforeEach
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public abstract class BaseTest {

    protected WebDriver driver; // Make it non-static
    protected PracticeFormPage practiceFormPage; // Keep as non-static

    @BeforeEach // Change to @BeforeEach
    public void setUp() {
        System.out.println("Setting up ChromeDriver...");
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless");
        // options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        String baseUrl = "https://demoqa.com/automation-practice-form";
        driver.get(baseUrl);
        System.out.println("Navigated to: " + baseUrl);
        System.out.println("Page Title: " + driver.getTitle());

        // Initialize Page Object
        practiceFormPage = new PracticeFormPage(driver);
    }

    @AfterEach // Change to @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed.");
        }
    }
}