package step_definitions;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import pages.HomePage;
import pages.LoginPage;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;

public class LoginSteps {

    private final TestContext context;
    private HomePage homePage;
    private LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("user logs in using {string} and {string}")
    public void user_logs_in_using_credentials(String username, String password) {
        homePage = new HomePage(context.getDriver());
        loginPage = homePage.ClickAccountLinkButtonToLogin();

        loginPage.getUsername(username);
        loginPage.getPassword(password);
    }

    @When("user submits the login form")
    public void user_submits_the_login_form() {
        DashboardPage dashboardPage = loginPage.clickLoginButton();
        context.setDashboardPage(dashboardPage);
    }

    @Then("user is taken to the account dashboard")
    public void user_is_taken_to_the_account_dashboard() {
        assertNotNull(context.getDashboardPage());
    }

    @Then("login success message is displayed")
    public void login_success_message_is_displayed() {
        String message = context.getDashboardPage().getParagraph();
        assertTrue(message.contains("Hello"));
    }
}
