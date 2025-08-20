package accountCreationFeature;

import Utils.BaseTest;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pageObjects.*;


public class accountCreationStepDef extends BaseTest {

    public AccountPage accountPage;
    public CreateNewAccountPage createNewAccountPage;
    public ConfirmationPage confirmationPage;


    @Given("I logged in the website")
    public void iLoggedInTheWebsite() {

        loginPage = setUp();

        accountPage = loginPage.enterUsername("Antonio")
                .enterPassword("Pirlo")
                .clickLogin();


    }

    @And("I go to create account page")
    public void iGoToCreateAccountPage() {
        createNewAccountPage = accountPage.goToCreateNewAccount();

    }

    @When("I fill in the account creation form with valid details")
    public void iFillInTheAccountCreationFormWithValidDetails() {
        confirmationPage = createNewAccountPage.selectAccountType().selectDeposit().clickOnNewOpenAccountBtn();

    }

    @Then("my account should be created successfully")
    public void myAccountShouldBeCreatedSuccessfully() {
        confirmationPage.verifyConfirmationMessage().getAccountNumber();
    }

    public static void main(String[] args) {
        io.cucumber.core.cli.Main.main(args);
    }
}



