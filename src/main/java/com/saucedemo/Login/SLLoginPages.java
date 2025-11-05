package com.saucedemo.Login;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;
import com.utilities.VerificationUtils;

import extent.utils.ExtentTestManager;

public class SLLoginPages {
	public WebDriver driver;
	public WebDriverWait wait;
	public VerificationUtils VP;
	 public SLLoginPages(WebDriver driv) {
		 if(driv==null) {
			 System.out.println("Driver is null");
		 }
		driver=driv;
		wait= new WebDriverWait(driver, Duration.ofSeconds(8));
		PageFactory.initElements(driver, this);
		VP=new VerificationUtils(ExtentTestManager.getTest());
	}
	 
	
	@FindBy(id="user-name")
	private WebElement usernameInput;
	
	@FindBy(id="password")
	private WebElement userPasswordInput;
	
	@FindBy(id="login-button")
	private WebElement SLLoginBtn;
	
	@FindBy(className ="title")
	private WebElement pageTitleText;
	
	@FindBy(xpath="//h3[@data-test='error']")
	private WebElement sllErrorText;
	
	public void fillLoginFormAndLogin(HashMap<String, String> data) {
		usernameInput.sendKeys(data.get("loginUsername"));
		userPasswordInput.sendKeys(data.get("loginPassword"));
		SLLoginBtn.click();	
		ExtentTestManager.getTest().info("Login Credentials typed");
		if(data.get("TestType").equalsIgnoreCase("Positive")) {
			wait.until(ExpectedConditions.visibilityOf(pageTitleText));
			ExtentTestManager.getTest().log(Status.PASS,"Login Success Page title displayed");	
			VP.verifyEquals("Products", pageTitleText.getText(), "Verifying Page Title");
		}else {
			wait.until(ExpectedConditions.visibilityOf(sllErrorText));
			ExtentTestManager.getTest().log(Status.PASS,"Login Failed");	
			VP.verifyEquals(data.get("ExpectedErrorMessage"), sllErrorText.getText(), "Swag Labs Login Error Message");
			
		}
		
	}

}
