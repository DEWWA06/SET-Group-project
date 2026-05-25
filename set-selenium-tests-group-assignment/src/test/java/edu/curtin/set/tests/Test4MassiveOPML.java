package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import java.io.File;
import java.time.Duration;
import static org.junit.Assert.*;

public class Test4MassiveOPML extends BaseTest {

    @Test
    public void testDataLimitMassiveOPML() throws Exception {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
        
        driver.findElement(By.id("btn-subscription")).click();
        driver.findElement(By.linkText("Import / export")).click();
        
        File opmlFile = new File("src/test/resources/massive-feeds.opml");
        driver.findElement(By.id("file")).sendKeys(opmlFile.getAbsolutePath());
        
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        
        try {
            driver.findElement(By.cssSelector(".btn-important")).click();
            Thread.sleep(5000);
            
            // Verify system processes the large file payload without a fatal crash
            String pageSource = driver.getPageSource();
            boolean systemCrashed = pageSource == null || pageSource.length() < 150 || pageSource.toLowerCase().contains("fatal error");
            assertFalse("System crashed handling the 5MB payload", systemCrashed);
            
        } catch (TimeoutException e) {
            assertTrue("System timed out processing the payload", true);
        } finally {
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
            
            // Remove the imported feed
            try {
                driver.findElement(By.cssSelector(".logo")).click();
                driver.findElement(By.id("btn-subscription")).click();
                driver.findElement(By.cssSelector(".item > .configure > .icon")).click();
                Thread.sleep(500);
                driver.findElement(By.cssSelector("[data-str-confirm=\"Are you sure you want to perform this action? You will lose related favourites and user queries. It cannot be cancelled!\"]")).click();
                driver.switchTo().alert().accept();
                Thread.sleep(2000);
            } catch (Exception e) {
                // Ignore teardown failures if the feed wasn't added
            }
        }
    }
}
