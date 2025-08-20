package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ConfirmationPage {

    private final WebDriver driver;

    public ConfirmationPage(WebDriver driver){
        this.driver = driver;
    }

    By confirmationMessage = By.cssSelector("#openAccountResult .title");
    By accountIdText = By.cssSelector("#newAccountId");

    public ConfirmationPage verifyConfirmationMessage(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage));

        System.out.println(driver.findElement(confirmationMessage).getText());

        Assert.assertEquals(driver.findElement(confirmationMessage).getText() , "Account Opened!");
        return new ConfirmationPage(driver);
    }

    public void getAccountNumber(){

        System.out.println(driver.findElement(accountIdText).getText());
    }

}
