package com.guru99.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditCustomerPage {
    WebDriver driver;

    public EditCustomerPage(WebDriver driver) {
        this.driver = driver;
    }


    public void SearcheditCustomer(String customerId) {
      driver.findElement(By.name("cusid")).sendKeys(customerId);;  
      driver.findElement(By.name("AccSubmit")).click();
    }

    public void updateCustomerDetails(String addressValue, String cityValue, String stateValue, String pinValue, String mobileNumberValue, String emailValue) {
        
        driver.findElement(By.name("addr")).clear();
        driver.findElement(By.name("addr")).sendKeys(addressValue);
        
        driver.findElement(By.name("city")).clear();
        driver.findElement(By.name("city")).sendKeys(cityValue);
        
        driver.findElement(By.name("state")).clear();
        driver.findElement(By.name("state")).sendKeys(stateValue);
        
        driver.findElement(By.name("pinno")).clear();
        driver.findElement(By.name("pinno")).sendKeys(pinValue);
        
        driver.findElement(By.name("telephoneno")).clear();
        driver.findElement(By.name("telephoneno")).sendKeys(mobileNumberValue);
        
        driver.findElement(By.name("emailid")).clear();
        driver.findElement(By.name("emailid")).sendKeys(emailValue);
        
        driver.findElement(By.name("sub")).click();
    }


    
}
