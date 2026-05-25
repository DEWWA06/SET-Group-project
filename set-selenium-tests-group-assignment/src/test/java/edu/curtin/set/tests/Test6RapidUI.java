package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import static org.junit.Assert.*;

public class Test6RapidUI extends BaseTest {

    @Test
    public void testStressRapidInteraction() throws Exception {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
        
        // Setup: Add a feed
        driver.findElement(By.cssSelector("#btn-add > .icon")).click();
        driver.findElement(By.id("url_rss")).sendKeys("https://news.ycombinator.com/rss");
        driver.findElement(By.cssSelector(".form-group:nth-child(6) .btn")).click();
        
        try {
            driver.findElement(By.cssSelector(".btn-important")).click();
        } catch (Exception e) {
            // Feed might already be added
        }
        
        Thread.sleep(1000);
        driver.findElement(By.cssSelector(".logo")).click();
        Thread.sleep(1000);
        
        // Get initial state
        String initialState = driver.findElement(By.cssSelector(".bookmark > .icon")).getAttribute("class");
        
        // Stress test: Toggle 10 times.
        for (int i = 0; i < 10; i++) {
            try {
                driver.findElement(By.cssSelector(".bookmark > .icon")).click();
            } catch (StaleElementReferenceException e) {
                driver.findElement(By.cssSelector(".bookmark > .icon")).click();
            }
            Thread.sleep(100); 
        }
        
        // Wait for all asynchronous requests to finalize
        Thread.sleep(3000);
        
        // Verify state consistency with a simple retry for stability
        String finalState = "";
        for(int i = 0; i < 3; i++) {
            try {
                finalState = driver.findElement(By.cssSelector(".bookmark > .icon")).getAttribute("class");
                break;
            } catch (StaleElementReferenceException e) {
                Thread.sleep(500);
            }
        }
        
        assertEquals("Backend desync detected after rapid UI interactions", initialState, finalState);
        
        // Teardown
        try {
            driver.findElement(By.id("btn-subscription")).click();
            driver.findElement(By.cssSelector(".item > .configure > .icon")).click();
            Thread.sleep(500);
            driver.findElement(By.cssSelector("[data-str-confirm=\"Are you sure you want to perform this action? You will lose related favourites and user queries. It cannot be cancelled!\"]")).click();
            driver.switchTo().alert().accept();
            Thread.sleep(2000);
        } catch (Exception e) {
            // Ignore teardown failures
        }
    }
}
