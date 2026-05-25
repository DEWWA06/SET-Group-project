package edu.curtin.set.tests;

import org.junit.Test;
import org.openqa.selenium.By;

public class Test1Login extends BaseTest {

    @Test
    public void testFunctionalLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("passwordPlain")).click();
        driver.findElement(By.id("passwordPlain")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();
    }
}
