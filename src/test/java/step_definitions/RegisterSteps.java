package step_definitions;

import context.TestContext;
import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.DashboardPage;
import pages.HomePage;
import pages.RegisterPage;

import static org.testng.AssertJUnit.assertTrue;

public class RegisterSteps {
    private final TestContext context;
    HomePage homePage;
    RegisterPage registerPage;
    DashboardPage dashboardPage;

    public RegisterSteps(TestContext context){
        this.context = context;
    }


    @Given("I'm on the any page on askomdch website")
    public void i_m_on_the_any_page_on_askomdch_website() {
        homePage = new HomePage(context.getDriver());
    }
    @When("I click on account link in navigation bar")
    public void i_click_on_account_link_in_navigation_bar() {
    registerPage = homePage.ClickAccountLinkButton();

    }
    @Then("User on account page")
    public void user_on_account_page() {

    }
    @When("user enters {string} and {string} with {string}")
    public void user_enters_and_with(String username, String email, String password) {
        registerPage.getUsername(username);
        registerPage.getEmail(email);
        registerPage.getPassword(password);
    }
    @When("user click on register")
    public void user_click_on_register() {
    dashboardPage = registerPage.clickRegisterButton();
    }
    @Then("user should be redirected to the Dashboard page")
    public void user_should_be_redirected_to_the_dashboard_page() {
        assertTrue(context.getDriver().getCurrentUrl().contains("account"));
    }
    @Then("user should see welcome message")
    public void user_should_see_welcome_message() {
        DashboardPage dashboardPage = new DashboardPage(context.getDriver());
        String message = dashboardPage.getParagraph();
        assertTrue(message.contains("Hello"));
    }


}
