package com.guru99.tests;
import com.guru99.base.BaseTest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.guru99.pages.LoginPage;
import com.guru99.pages.NewCustomerPage;
import com.guru99.utils.ScreenshoUtils;
import com.guru99.pages.DeleteCustomerPage;
import com.guru99.pages.EditCustomerPage;
import com.guru99.pages.HomePage;


public class HomePageTest extends BaseTest  {
    
   /* public void testClickNewCustomer() {

        
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("mngr123456", "password123");

        
        
        HomePage homePage = new HomePage(driver);  
        homePage.clickNewCustomer();

        //String actualTitleNewCust = driver.getTitle();
        //Assert.assertTrue(actualTitleNewCust.contains("Guru99 Bank New Customer Entry Page"));
 */
       
static String customerID;

    @Test(priority = 1) 
    public void testAddNewCustomer() throws InterruptedException {
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("mngr652920", "YmUhUqu");

         try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert appeared: " + alert.getText());
            alert.accept();
            Assert.fail("Login failed due to alert.");
        } catch (NoAlertPresentException e) {
            // No alert means login likely succeeded
        }

        String expectedTitle = "Guru99 Bank Manager HomePage";
        String actualTitle = driver.getTitle();
        System.out.println(actualTitle);

        Assert.assertEquals(actualTitle, expectedTitle);
        //Thread.sleep(2000);
        HomePage homePage = new HomePage(driver);  
        homePage.clickNewCustomer();
        //Thread.sleep(2000);
         NewCustomerPage newCustomerPage = new NewCustomerPage(driver);
        newCustomerPage.createNewCustomer("Sanket", "male", "10-10-1990", "123 Main St", "Pune", "Maharashtra", "411001", "9876540000", "sanket" + System.currentTimeMillis() + "@mail.com", "password123");
        

       
        String expectedSuccessMessage = "Customer Registered Successfully!!!";
        String actualSuccessMessage = driver.findElement(org.openqa.selenium.By.xpath("//p[@class='heading3']")).getText();
        Assert.assertEquals(actualSuccessMessage, expectedSuccessMessage);


        String successMsg = newCustomerPage.getSuccessMessage();
    Assert.assertTrue(successMsg.contains("Customer Registered Successfully"));

    // ✅ Capture Customer ID
    customerID = newCustomerPage.getCustomerID();
    System.out.println("Generated Customer ID: " + customerID);

    ScreenshoUtils.captureScreenshot(driver, "NewCustomerCreation");
    

}
@Test(priority = 2)
public void EditCustomerPageTest() {

    LoginPage loginPage = new LoginPage(driver);
        loginPage.login("mngr652920", "YmUhUqu");
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert appeared: " + alert.getText());
            alert.accept();
            Assert.fail("Login failed due to alert.");
        } catch (NoAlertPresentException e) {
            // No alert means login likely succeeded
        }
    // Implementation for editing customer page test
HomePage homePage = new HomePage(driver);  
    homePage.clickEditCustomer();

    EditCustomerPage editCustomerPage = new EditCustomerPage(driver);

    editCustomerPage.SearcheditCustomer(customerID); // Example customer ID

    editCustomerPage.updateCustomerDetails("456 New St", "Mumbai", "Maharashtra", "400001", "9876543210", "test@example.com");

    ScreenshoUtils.captureScreenshot(driver, "EditCustomerDetailsUpdated");
    
}
@Test(priority = 3)
public void deleteCustomerTest(){

LoginPage loginPage = new LoginPage(driver);
loginPage.login("mngr652920", "YmUhUqu");
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert appeared: " + alert.getText());
            alert.accept();
            Assert.fail("Login failed due to alert.");
        } catch (NoAlertPresentException e) {
            // No alert means login likely succeeded
        }

        HomePage homePage = new HomePage(driver);
        homePage.clickDeleteCustomer();

        DeleteCustomerPage deleteCustomerPage = new DeleteCustomerPage(driver);
        deleteCustomerPage.deleteCustomer(customerID);

        ScreenshoUtils.captureScreenshot(driver, "DeleteCustomer");

}


}