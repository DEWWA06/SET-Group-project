package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;
import static org.junit.Assert.*;

public class Test2DashboardLoad extends BaseTest {

    @Test
    public void testPerformanceDashboardLoad() {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        
        long startTime = System.currentTimeMillis();
        driver.findElement(By.id("loginButton")).click();
        long loadTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Dashboard load time: " + loadTime + "ms");
        assertTrue("Dashboard load time is over 3 seconds: " + loadTime + "ms", loadTime < 3000);
    }
}
