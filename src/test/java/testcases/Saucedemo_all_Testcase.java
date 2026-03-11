package testcases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.extentreports.model.Log;
import POM_Pages.CartPage_POM;
import POM_Pages.CheckoutPage_POM;
import POM_Pages.HomePage_ProductPage_POM;
import POM_Pages.LoginPage_POM;
import helper.BaseTest;
import utilities.Excel_Utility;
import utilities.Wait_Utility;

public class Saucedemo_all_Testcase extends BaseTest {
  @Test(priority=0)
  public void login_Testcase() throws IOException, InterruptedException {
	  String user = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_login", 1, 0);
	  String pass = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_login", 1, 1);
	  
	  LoginPage_POM lg=new LoginPage_POM(wd);
	  HomePage_ProductPage_POM hm = new HomePage_ProductPage_POM(wd);
	  
	  lg.login(user, pass);
	  Thread.sleep(2000);
	  hm.logout_process();
	  log.info("Login & Logout Successful");
  }
  
  @Test(priority=2)
  public void add_to_cart_testcase() throws IOException, InterruptedException {
	  String user = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_address", 1, 0);
	  String pass = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_address", 1, 1);
	  
	  LoginPage_POM lg=new LoginPage_POM(wd);
	  HomePage_ProductPage_POM hm = new HomePage_ProductPage_POM(wd);
	  
	  lg.login(user, pass);
	  log.info("Login Successful");
	  Thread.sleep(2000);
	  hm.click_on_add_to_cart_button();
	  Thread.sleep(2000);
	  hm.click_on_cart_icon();
	  log.info("Product added and cart opened");
	  
	  hm.logout_process();
	  log.info("User logged out");
	 // Wait_Utility.waitForElementClickable(driver, By.id("add-to-cart-sauce-labs-backpack"),10).click();
	//  driver.findElement(By.className("shopping_cart_link")).click();
	  
  }
  
  @Test(priority=3)
  public void checkout_n_address_testcase() throws IOException, InterruptedException {
	  String user = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_login", 1, 0);
	  String pass = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_login", 1, 1);	  
	  String fname = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_address", 1, 1);
	  String lname = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_address", 1, 1);
	  String zip = Excel_Utility.getCellData("C:\\Users\\ITVEDANT19\\Desktop\\MyProject-jenkins\\Saucedemo_Automation\\src\\test\\resources\\Test_data.xlsx", "saucedemo_address", 1, 1);
	  
	  LoginPage_POM lg= new LoginPage_POM(wd);
	  HomePage_ProductPage_POM hm = new HomePage_ProductPage_POM(wd);
	  CartPage_POM ct = new CartPage_POM(wd);
	  CheckoutPage_POM ch=new CheckoutPage_POM(wd);
	  
	  lg.login(user, pass);
	  log.info("Login Successful");
	  Thread.sleep(2000);
	  
	  hm.click_on_add_to_cart_button();
	  Thread.sleep(2000);
	  hm.click_on_cart_icon();
	  log.info("Product added and cart opened");
	  
	  ct.click_on_checkout_button();
	  log.info("Navigating to checkout page for adding address details");
	  Thread.sleep(2000);
	  ch.enterDetails(fname, lname, zip);
	  log.info("Address details entered");
	  Thread.sleep(2000);
	  
	  ch.clickFinish();
	  Thread.sleep(2000);
	  String successMsg = wd.findElement(By.className("complete-header")).getText();
	  Assert.assertEquals(successMsg, "Thank you for your order!");
	  log.info("Order placed successfully");
	  
	  ch.click_on_Back_Home();
	  log.info("Back to home");
	  
	  
	  //Wait_Utility.waitForElementClickable(wd By.id("logout_sidebar_link"),10);
	  hm.logout_process();
	  log.info("User_logged out");
	  Thread.sleep(2000);
  }
}