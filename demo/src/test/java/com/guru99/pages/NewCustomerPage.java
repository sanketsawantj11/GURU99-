package com.guru99.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.guru99.utils.ScreenshoUtils;

public class NewCustomerPage {

    WebDriver driver;
    public static String customerID;
    public NewCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

        

    public void createNewCustomer(String nameValue, String genderValue, String dobValue, String addressValue, String cityValue, String stateValue, String pinValue, String mobileNumberValue, String emailValue, String passwordValue) {
        
        WebElement name = driver.findElement(By.name("name"));
        WebElement gender = driver.findElement(By.name("rad1"));
        WebElement DOB = driver.findElement(By.id("dob"));
        WebElement address = driver.findElement(By.xpath("//textarea[@name='addr']"));
        WebElement city = driver.findElement(By.name("city"));
        WebElement state = driver.findElement(By.name("state"));
        WebElement pin = driver.findElement(By.name("pinno"));
        WebElement mobileNumber = driver.findElement(By.name("telephoneno"));
        WebElement email = driver.findElement(By.name("emailid"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement submitBtn = driver.findElement(By.name("sub"));

       
        
        name.sendKeys(nameValue);
        gender.sendKeys(genderValue);
        DOB.sendKeys(dobValue); 
        address.sendKeys(addressValue);
        city.sendKeys(cityValue);
        state.sendKeys(stateValue);
        pin.sendKeys(pinValue); 
        mobileNumber.sendKeys(mobileNumberValue);
        email.sendKeys(emailValue);
        password.sendKeys(passwordValue);
        submitBtn.click();
      
        ScreenshoUtils.captureScreenshot(driver, "NewCustomerFormFilled");
        
    }

    public String getSuccessMessage() {
        WebElement successMessage = driver.findElement(By.xpath("//p[@class='heading3']"));
        return successMessage.getText();
    }

    public String getCustomerID() {
        WebElement customerID = driver.findElement(By.xpath("//table[@id='customer']/tbody/tr[4]/td[2]"));
        String customerIDValue = customerID.getText();
        System.out.println("Customer ID: " + customerIDValue);
        return customerIDValue;
   
    
    }

}
