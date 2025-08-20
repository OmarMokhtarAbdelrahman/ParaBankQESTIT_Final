package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateNewAccountPage {

    private final WebDriver driver;

    public CreateNewAccountPage(WebDriver driver){
        this.driver = driver;
    }

    By accountTypeDropdown = By.id("type");
    By depositAmountDropdown = By.id("fromAccountId");
    By openNewAccountBtn = By.xpath("//input[@type = 'button']");

    public CreateNewAccountPage selectAccountType(){

        WebElement dropdown = driver.findElement(accountTypeDropdown);
        Select select = new Select(dropdown);

        select.selectByVisibleText("SAVINGS");

        return new CreateNewAccountPage(driver);
    }

    public CreateNewAccountPage selectDeposit(){

        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));

        wait.until(d -> driver.findElement(depositAmountDropdown).isDisplayed());

        WebElement dropdown = driver.findElement(depositAmountDropdown);
        Select select = new Select(dropdown);

        select.selectByIndex(1);

        return new CreateNewAccountPage(driver);
    }

    public ConfirmationPage clickOnNewOpenAccountBtn(){

        driver.findElement(openNewAccountBtn).click();
        return new ConfirmationPage(driver);
    }
}
