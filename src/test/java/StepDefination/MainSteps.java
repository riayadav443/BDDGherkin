package StepDefination;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class MainSteps {
    @Given("User is on NetBanking landing page")
    public void user_is_on_net_banking_landing_page() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("User landed on netbanking page");
    }
    @When("User login into application")
    public void user_login_into_application() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("User logged into application");
    }
    @Then("Home Page is displayed")
    public void home_page_is_displayed() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Home page is displayed");
    }
    @Then("Cards are displayed")
    public void cards_are_displayed() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Cards are displayed");
    }

    @Given("User is on Practice landing page")
    public void userIsOnPracticeLandingPage() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("User is on Practice landing page");
        Assert.assertTrue(false);
    }

    @When("User Sign up into application")
    public void userSignUpIntoApplication(List<String> data) {
        // Write code here that turns the phrase above into concrete
        //driver.findElements(sendKeys(data.get(0));
        System.out.println(data.get(0));
        System.out.println(data.get(1));
        System.out.println(data.get(2));
    }

    @When("User login into application with {string} and password {string}")
    public void userLoginIntoApplicationWithAndPassword(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("User login into application");
    }

    @When("^User login into application with (.+) and (.+) combination$")
    public void userLoginIntoApplicationWithAndCombination(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions

    }

    @Given("setup the entries in database")
    public void setupTheEntriesInDatabase() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("*************");
        System.out.println("Setup the entries in database");
    }

    @When("launch the browser from config variables")
    public void launchTheBrowserFromConfigVariables() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Launch the browser from config variables");
    }

    @Then("hit the home page URL of banking site")
    public void hitTheHomePageURLOfBankingSite() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Hit the home page URL of banking site");
    }
}
