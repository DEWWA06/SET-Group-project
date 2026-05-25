package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import static org.junit.Assert.*;

public class Test7InvalidFeed extends BaseTest {

    @Test
    public void testFunctionalInvalidFeed() throws Exception {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
        
        driver.findElement(By.cssSelector("#btn-add > .icon")).click();
        driver.findElement(By.id("url_rss")).sendKeys("http://this-url-definitely-does-not-exist.com/rss");
        driver.findElement(By.cssSelector(".form-group:nth-child(6) .btn")).click();
        
        // Wait for the backend to attempt the connection and return an error
        Thread.sleep(5000);
        
        // Verify that the system displays a user-readable error message instead of a crash
        String errorText = driver.findElement(By.id("notification")).getText();
        System.out.println("Error message received: " + errorText);
        
        assertTrue("Error message was empty or not found", errorText.length() > 0);
        assertTrue("Expected error message to mention failure", 
            errorText.toLowerCase().contains("could not be added") || errorText.toLowerCase().contains("logs"));
    }
}
