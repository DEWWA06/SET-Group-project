package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.Assert.*;

public class Test3AddFeed extends BaseTest {

    @Test
    public void testFunctionalAddFeed() throws InterruptedException {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
        
        driver.findElement(By.cssSelector("#btn-add > .icon")).click();
        driver.findElement(By.id("url_rss")).sendKeys("https://news.ycombinator.com/rss");
        driver.findElement(By.cssSelector(".form-group:nth-child(6) .btn")).click();
        driver.findElement(By.cssSelector(".form-group:nth-child(12) .btn-important")).click();
        
        // Verify feed was added successfully
        WebElement successAlert = driver.findElement(By.cssSelector(".alert-success"));
        assertNotNull("Success message didn't pop up", successAlert);
        
        // Remove the imported feed
        Thread.sleep(1000);
        driver.findElement(By.cssSelector(".logo")).click();
        driver.findElement(By.id("btn-subscription")).click();
        driver.findElement(By.cssSelector(".item > .configure > .icon")).click();
        Thread.sleep(500);
        driver.findElement(By.cssSelector("[data-str-confirm=\"Are you sure you want to perform this action? You will lose related favourites and user queries. It cannot be cancelled!\"]")).click();
        driver.switchTo().alert().accept();
        Thread.sleep(2000);
    }
}
