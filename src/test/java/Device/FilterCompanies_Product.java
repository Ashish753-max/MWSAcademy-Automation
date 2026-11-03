package Device;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class FilterCompanies_Product {

	public static void main(String[] args) throws IOException, InterruptedException {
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
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div[1]/div/div/form/div[2]/button"))).click();
		
		// click on Product section
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Devices']"))).click();
		
		// click on filter devices button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Filter devices']"))).click();

		// click on All companies dropdown
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[normalize-space()='Company']/following::button[@aria-haspopup='listbox'][1]"))).click();

		// select the first company from the dropdown
		WebElement company = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//input[@placeholder='Search...']/ancestor::div[contains(@class,'fixed')][1]//button[not(normalize-space()='All Companies')])[1]")));
		String companyName = company.getText().trim();
		company.click();

		// click on apply filters button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Apply Filters']"))).click();

		// wait until the table shows only the devices of the selected company
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/tbody/tr[td[normalize-space()='" + companyName + "']]")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//table/tbody/tr[not(td[normalize-space()='" + companyName + "'])]")));
		// Create screenshots folder if it doesn't exist
        File screenshotsFolder = new File("screenshots");
        if (!screenshotsFolder.exists()) {
            screenshotsFolder.mkdirs();
        }
        
        // Take screenshot with the file name
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
        String screenshotPath = "screenshots/FilterCompanies_Product.png";
        Files.copy(srcFile, new File(screenshotPath));
        
        System.out.println("Screenshot saved at: " + screenshotPath);

	}

}
