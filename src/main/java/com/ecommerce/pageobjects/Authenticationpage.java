package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Authenticationpage {
	private WebDriver driver;
	final private By nametf = By.id("name");
	final private By emailtf = By.id("email");
	final private By pswtf = By.id("password");
	final private By regbtn = By.xpath("//button[@type='submit']");
	
	public Authenticationpage(WebDriver driver) {
		this.driver = driver;
	}
	public void entervalidname(String namevalue) {
		driver.findElement(nametf).sendKeys("namevalue");
	}
	public void entervalidemail(String emailvalue) {
		driver.findElement(emailtf).sendKeys("emailvalue");
	}
	public void entervalidpsw(String pswlvalue) {
		driver.findElement(pswtf).sendKeys("pswlvalue");
	}
	public void clicksubmit() {
		driver.findElement(regbtn).click();
	}
	public void Registerpage(String namevalue, String emailvalue, String pswvalue) {
		driver.findElement(nametf).sendKeys("namevalue");
		driver.findElement(emailtf).sendKeys("emailvalue");
		driver.findElement(pswtf).sendKeys("pswlvalue");
		driver.findElement(regbtn).click();
	}
}
