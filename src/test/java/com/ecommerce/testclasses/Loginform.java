package com.ecommerce.testclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.Authenticationpage;
import com.ecommerce.pageobjects.Registerationpage;

public class Loginform {
	WebDriver driver;
//	Authenticationpage ap;
	Registerationpage rp;
	@BeforeMethod
	public void precondition() {
		driver= new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
	}
//	@Test
//	public void empty_fields() {
//		Authenticationpage ap = new Authenticationpage(driver);
//		rp.Loginpage(" "," ");
//	}
	
	@Test
	public void invalid_data() {
		Registerationpage rp = new Registerationpage(driver);
		rp.Registerpage("Jayanth","qspgmail@.com","passwordval");
	}
	}
