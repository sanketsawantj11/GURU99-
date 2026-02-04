package com.guru99.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteCustomerPage {


    WebDriver driver;

    public DeleteCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void deleteCustomer(String customerId) {
        driver.findElement(By.name("cusid")).sendKeys(customerId);
        driver.findElement(By.name("AccSubmit")).click();

       Alert action = driver.switchTo().alert();
        action.accept(); 
    }

}
