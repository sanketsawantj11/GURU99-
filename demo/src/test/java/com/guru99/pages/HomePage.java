package com.guru99.pages;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickNewCustomer() {
    WebElement newCustLink =driver.findElement(By.xpath("/html/body/div[3]/div/ul/li[2]/a"));
    newCustLink.click();
    }

    public void clickEditCustomer() {
        WebElement editCustLink = driver.findElement(By.xpath("/html/body/div[3]/div/ul/li[3]/a"));
        editCustLink.click();
    }

    public void clickDeleteCustomer() {

        
        WebElement deleteCustLink = driver.findElement(By.xpath("/html/body/div[3]/div/ul/li[4]/a"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.elementToBeClickable(deleteCustLink)).click();    
    }

}
