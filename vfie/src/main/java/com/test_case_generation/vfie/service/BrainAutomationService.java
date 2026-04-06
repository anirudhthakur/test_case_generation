package com.test_case_generation.vfie.service;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Service;

@Service
@SuppressWarnings("unused")
public class BrainAutomationService {

    private static final String WEBSITE_URL = "https://ilrnaaqua02/AQEBrain/#/chat";

    @SuppressWarnings({"CallToPrintStackTrace", "UseSpecificCatch"})
    public String uploadFile(String message, String docName) {
        // Set up WebDriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\anirudht\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Configure WebDriver (e.g., headless mode for server environments)
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "incognito");
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        WebDriver driver1 = new ChromeDriver(options);

        try {
            // Open the website
            driver1.get(WEBSITE_URL);

            // // Wait for the file input to appear
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(30));

            // WebElement validate = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Sign in']")));
            // WebElement emailInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='email']")));
            // emailInput.sendKeys("");
            // WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Next']")));
            // nextButton.click();
            // WebElement passwordInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='password']")));
            // passwordInput.sendKeys("");
            // WebElement signinButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Sign in']")));
            // signinButton.click();
            WebElement askLisa = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//* [local-name()='svg']//* [local-name()='rect' and @fill='#FFFFFF'])[3]")));

            askLisa.click();
            //wait.until(driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
            //WebDriverWait wait2 = new WebDriverWait(driver1, Duration.ofSeconds(5));
            //WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='domain-dropdown-cell']")));
            // WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'domain-dropdown-cell')]//mat-select)[1]")));
            // dropdown.click();

            WebDriverWait wait3 = new WebDriverWait(driver1, Duration.ofSeconds(5));
            System.out.println("Test");
            WebElement dropdown = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("(//div[contains(@class,'domain-dropdown-cell')]//mat-select)[1]")
                    )
            );
            System.out.println("Test1");
            // Wait for the trigger span, not mat-select
            WebElement trigger = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[contains(@class,'domain-dropdown-cell')]//mat-select)[1]//div[contains(@class,'mat-mdc-select-trigger')]")
                    )
            );
            System.out.println("Test2");
            // Scroll & click
            ((JavascriptExecutor) driver1).executeScript("arguments[0].scrollIntoView(true);", trigger);
            trigger.click();

            System.out.println("Anirudh");
            WebElement tcdesign = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Design')]")));
            tcdesign.click();
            // WebElement attachfile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//mat-icon[text()='attach_file']]")));
            // attachfile.click();
            WebElement fileInput = driver1.findElement(By.xpath("//input[@type='file']"));
            fileInput.sendKeys(docName);
            WebElement inputField = driver1.findElement(By.xpath("//input[contains(@placeholder,'Type your message')]"));
            inputField.sendKeys(message);
            WebElement clickSend = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Send']")));
            clickSend.click();
            //wait.until(driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));

            WebDriverWait wait1 = new WebDriverWait(driver1, Duration.ofSeconds(50));
            WebElement responseElement = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(@class, 'chatResponseTxt')])[2]")));
            String previousText = "";
            String currentText = "";

// Loop to wait until the text stops changing
            while (true) {
                currentText = responseElement.getText(); // Fetch the current text
                if (currentText.equals(previousText)) { // Check if the text has stopped updating
                    break;
                }
                previousText = currentText; // Update the previousText for the next iteration
                Thread.sleep(1000); // Small delay before checking again (adjust if needed)
            }

// Store the fully loaded text
            String responseText = currentText;

// Print the final text
            // System.out.println("Extracted text: " + responseText);
            return responseText;
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("File upload failed.");
            return "File Upload Failed";
        } finally {
            // Close the browser
            //driver1.close();
        }
    }

}
