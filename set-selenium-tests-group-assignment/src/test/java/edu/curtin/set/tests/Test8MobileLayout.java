package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import static org.junit.Assert.*;

public class Test8MobileLayout extends BaseTest {

    @Test
    public void testUsabilityMobileResize() throws InterruptedException {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
        
        // Force the browser into mobile dimensions (iPhone X size)
        driver.manage().window().setSize(new Dimension(375, 812));
        
        // Locate the hamburger menu icon that only appears on small screens
        WebElement hamburgerMenu = driver.findElement(By.cssSelector("#nav_menu_toggle_aside .icon"));
        assertTrue("Mobile hamburger menu should be visible at 375px width", hamburgerMenu.isDisplayed());
        
        // Open the mobile navigation menu
        hamburgerMenu.click();
        
        // Wait for the slide-out animation to complete
        Thread.sleep(1000);
        
        // Verify that the navigation elements are now interactable
        WebElement subscriptionLink = driver.findElement(By.id("btn-subscription"));
        assertTrue("Navigation links should be visible in the expanded mobile menu", subscriptionLink.isDisplayed());
    }
}
