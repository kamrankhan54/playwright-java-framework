package steps;

import com.microsoft.playwright.*;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {
  private static Playwright playwright;
  private static Browser browser;
  private static BrowserContext context;
  private static Page page;

  @Given("I open the Domtree login page")
  public void i_open_login_page() {
    if (playwright == null) {
      playwright = Playwright.create();
      browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }
    context = browser.newContext();
    page = context.newPage();
    page.navigate("https://www.domtree.com/login");
  }

  @When("I log in with username {string} and password {string}")
  public void i_log_in_with_username_and_password(String username, String password) {
      // Fill username field
      page.fill("input[name='email']", username);
  
      // Fill password field
      page.fill("input[name='password']", password);
  
      // Click login button
      page.click("button[type='submit']");
  }


  @Then("I should see the login success message")
  public void i_should_see_the_dashboard() {
    page.waitForURL("**/login-success");
    assertTrue(page.isVisible("text=Login Successful"));
    context.close();
  }

  @Then("I should see an invalid login error message")
  public void i_should_see_invalid_login_error_message() {
      // Wait for the error message element to appear
      Locator errorMessage = page.locator(".error-message");
  
      errorMessage.waitFor(new Locator.WaitForOptions().setTimeout(5000));
  
      String text = errorMessage.textContent().trim();
  
      // Adjust the expected message to match your UI exactly
      assertEquals("Invalid username or password", text);
  }
  
}
