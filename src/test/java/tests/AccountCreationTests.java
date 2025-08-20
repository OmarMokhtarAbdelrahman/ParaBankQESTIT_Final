package tests;

import Utils.BaseTest;
import org.testng.annotations.Test;
import pageObjects.AccountPage;
import pageObjects.ConfirmationPage;
import pageObjects.CreateNewAccountPage;
import pageObjects.LoginPage;

public class AccountCreationTests extends BaseTest {

    public LoginPage loginPage;
    public AccountPage accountPage;
    public CreateNewAccountPage createNewAccountPage;
    public ConfirmationPage confirmationPage;

    @Test
    public void createNewAccountSuccess(){

        loginPage = new LoginPage(driver);

        accountPage =  loginPage.enterUsername("Antonio").enterPassword("Pirlo").clickLogin();

        createNewAccountPage =  accountPage.goToCreateNewAccount();

        confirmationPage = createNewAccountPage.selectAccountType().selectDeposit().clickOnNewOpenAccountBtn();

        confirmationPage.verifyConfirmationMessage().getAccountNumber();

        tearDown();
    }
}
