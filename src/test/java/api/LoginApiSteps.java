package api;

import io.cucumber.java.en.*;
import java.net.http.*;
import java.net.URI;
import static org.junit.jupiter.api.Assertions.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


public class LoginApiSteps {

    private HttpResponse<String> response;
    private String username;
    private String password;
    private URI loginUri;

    @Given("I have a valid username and an invalid password")
    public void i_have_valid_username_and_invalid_password() {
        // Use env var if present, otherwise demo username
        username = System.getenv("DOMTREE_USER");
        if (username == null || username.isEmpty()) {
            username = "demo@example.com"; // fallback for template
        }

        // Intentionally wrong password
        password = "WRONG_PASSWORD_123!";

        // Use env override if set, otherwise your real API URL
        String loginUrl = System.getenv("DOMTREE_LOGIN_URL");
        if (loginUrl == null || loginUrl.isBlank()) {
            loginUrl = "https://www.domtree.com/api/login";
        }
        loginUri = URI.create(loginUrl);
    }

    @When("I send the login API request")
    public void i_send_the_login_api_request() throws Exception {
        var client = HttpClient.newHttpClient();

        // Match your real payload: {username: "...", password: "..."}
        String requestBody = """
        {
          "username": "%s",
          "password": "%s"
        }
        """.formatted(username, password);

        var request = HttpRequest.newBuilder()
            .uri(loginUri)
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
            .build();

        response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("[API] Status: " + response.statusCode());
        System.out.println("[API] Body:   " + response.body());
    }

    @Then("the API should return invalid credential response")
    public void the_api_should_return_invalid_credential_response() throws Exception {
    
        // Assert HTTP status
        assertEquals(401, response.statusCode(),
                "Expected 401 Unauthorized but got: " + response.statusCode());
    
        // Parse JSON body
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.body());
    
        // Extract fields
        boolean success      = json.get("success").asBoolean();
        int status           = json.get("status").asInt();
        String message       = json.get("message").asText();
        String error         = json.get("error").asText();
    
        // Assert values (clean & readable)
        assertFalse(success, "Expected success=false");
        assertEquals(401, status, "Expected status=401");
        assertEquals("Invalid username or password", message,
                     "Incorrect error message");
        assertEquals("INVALID_CREDENTIALS", error,
                     "Incorrect error code");
    }
}
