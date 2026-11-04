package Profile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Update_ProfilePhoneNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
ChromeDriver driver = new ChromeDriver();
        
        // maximize the window
        driver.manage().window().maximize();
        
        // open the website 
        driver.get("https://mwstraining.com/");
        
        // enter mail
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Enter Email']"))).sendKeys("ashishappnox1@gmail.com");
        
        // enter password
        wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//input[@placeholder='••••••••']"))).sendKeys("Ashish@567");
		
				// click on login button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']"))).click();
		
		// click on setting  
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Settings']"))).click();
		
		
		// click on edit button
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Edit']"))).click();
		
		//remove number from phone number field
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id=\"app-scroll-container\"]/div/div/main/div/div/div[2]/div/div/div[2]/div[4]/div/div/div/div/div[2]/input"))).clear();
		
		// enter new number
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id=\"app-scroll-container\"]/div/div/main/div/div/div[2]/div/div/div[2]/div[4]/div/div/div/div/div[2]/input"))).sendKeys("3219876543");
		
		// click on save button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Save']"))).click();

	}

}
