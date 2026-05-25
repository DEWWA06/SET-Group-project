package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.Assert.*;

public class Test5ArticleInteraction extends BaseTest {

    @Test
    public void testFunctionalArticleInteraction() throws Exception {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
        
        // Setup: Add a feed to ensure we have articles to interact with
        driver.findElement(By.cssSelector("#btn-add > .icon")).click();
        driver.findElement(By.id("url_rss")).sendKeys("https://news.ycombinator.com/rss");
        driver.findElement(By.cssSelector(".form-group:nth-child(6) .btn")).click();
        driver.findElement(By.cssSelector(".form-group:nth-child(12) .btn-important")).click();
        Thread.sleep(1000);
        
        driver.findElement(By.cssSelector(".logo")).click();
        Thread.sleep(1000);
        
        // Interaction 1: Star an article and verify filter
        driver.findElement(By.cssSelector(".bookmark > .icon")).click();
        driver.findElement(By.cssSelector("#toggle-starred > .icon")).click();
        Thread.sleep(500);
        assertTrue("Starred article did not appear in the filter", driver.findElements(By.linkText("Hacker News")).size() > 0);
        
        driver.findElement(By.cssSelector("#toggle-starred > .icon")).click();
        Thread.sleep(500);
        
        // Interaction 2: Mark an article as read and verify filter
        driver.findElement(By.cssSelector(".read > .icon")).click();
        driver.findElement(By.cssSelector("#toggle-read > .icon")).click();
        driver.findElement(By.cssSelector("#toggle-unread > .icon")).click();
        Thread.sleep(500);
        assertTrue("Read article did not appear in the read filter", driver.findElements(By.linkText("Hacker News")).size() > 0);
        
        driver.findElement(By.cssSelector("#toggle-read > .icon")).click();
        
        // Teardown: Remove the feed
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
