package com.example.scb.chennai.denali.e_2_e_demo;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class GoogleHomePageTest {

    private void acceptConsentIfPresent(WebDriver driver) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(d -> {
                        try {
                            WebElement e = d.findElement(By.id("L2AGLb"));
                            if (e.isDisplayed()) { e.click(); return true; }
                        } catch (Exception ignored) {}
                        try {
                            d.switchTo().frame(0);
                            WebElement e = d.findElement(By.id("introAgreeButton"));
                            if (e.isDisplayed()) { e.click(); return true; }
                        } catch (Exception ignored) {} finally {
                            try { d.switchTo().defaultContent(); } catch (Exception ignored2) {}
                        }
                        return false;
                    });
        } catch (Exception ignored) { /* consent not shown */ }
    }

    /** Wait until either the TITLE contains the query OR the URL has q=<query> */
    private void waitForQueryReflected(WebDriver driver, String query) {
        final String q = query.toLowerCase();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until((ExpectedCondition<Boolean>) d -> {
            if (d == null) return false;
            String title = d.getTitle();
            String url   = d.getCurrentUrl();
            // If Google shows anti-bot page, bail out early to avoid long timeouts
            if (url != null && (url.contains("/sorry/") || url.contains("consent.google"))) {
                return true; // we’ll assert later and fail clearly
            }
            boolean titleOk = title != null && title.toLowerCase().contains(q);
            boolean urlOk   = url   != null && url.toLowerCase().contains("q=" + q);
            return titleOk || urlOk;
        });
    }

    @BeforeClass public void beforeClass() { System.out.println("Before Class..."); }
    @AfterClass  public void afterClass()  { System.out.println("After Class..."); }
    @BeforeMethod public void beforeMethod() { System.out.println("Before Method..."); }
    @AfterMethod  public void afterMethod()  { System.out.println("After Method..."); }

    // ❌ keep this failing on purpose (wrong expectation)
    @Test
    public void validatePage_Hello_fail() {
        System.setProperty("webdriver.edge.driver", "C:/selenimumdrivers/msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.google.co.in");
            acceptConsentIfPresent(driver);

            GoogleHomePage pom = new GoogleHomePage(driver);
            pom.setContent("Hello");
            pom.search();

            waitForQueryReflected(driver, "Hello");

            String title = driver.getTitle();
            // Deliberate fail
            Assert.assertTrue(title.startsWith("HelloHello"),
                    "Deliberate fail: expected title to start with 'HelloHello' but was: " + title);
        } finally {
            driver.quit();
        }
    }

    // ✅ this one should PASS (accept title OR URL evidence)
    @Test
    public void validatePage_Horse_pass() {
        System.setProperty("webdriver.edge.driver", "C:/selenimumdrivers/msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.google.co.in");
            acceptConsentIfPresent(driver);

            GoogleHomePage pom = new GoogleHomePage(driver);
            pom.setContent("Horse");
            pom.search();

            waitForQueryReflected(driver, "Horse");

            String title = driver.getTitle();
            String url   = driver.getCurrentUrl();
            String signal = (title != null && !title.isBlank()) ? title : url;

            // Pass if either title contains 'Horse' OR URL includes q=Horse
            boolean ok = (signal != null) &&
                    (signal.toLowerCase().contains("horse") || url.toLowerCase().contains("q=horse"));

            Assert.assertTrue(ok, "Expected title/URL to reflect 'Horse' but was: " + signal);
        } finally {
            driver.quit();
        }
    }

    // ❌ another fail on purpose (kept for your 1-pass, 1-fail requirement; remove if you only want two)
    @Test
    public void validatePage_failPurpleSkill() {
        System.setProperty("webdriver.edge.driver", "C:/selenimumdrivers/msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.google.co.in");
            acceptConsentIfPresent(driver);

            GoogleHomePage pom = new GoogleHomePage(driver);
            pom.setContent("Hello");
            pom.search();

            waitForQueryReflected(driver, "Hello");

            String title = driver.getTitle();
            Assert.assertTrue(title.startsWith("PurpleSkill"),
                    "Deliberate fail: expected title to start with 'PurpleSkill' but was: " + title);
        } finally {
            driver.quit();
        }
    }
}
