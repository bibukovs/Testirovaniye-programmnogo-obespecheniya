package ua.edu.kibit.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class CreditApiSteps {

    private static final String BASE_URL =
            System.getProperty("credit.api.url", "http://localhost:8082");

    private final HttpClient client = HttpClient.newHttpClient();
    private HttpResponse<String> response;

    @Given("the credit service is running")
    public void theCreditServiceIsRunning() throws InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();
        try {
            client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            fail("Credit service is not reachable at " + BASE_URL + ". Start the service first.");
        }
    }

    @When("I send a POST request to {string} with body:")
    public void iSendAPostRequestWithBody(String path, String body) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatus) {
        assertEquals(expectedStatus, response.statusCode(),
                "Unexpected status. Response body: " + response.body());
    }

    @Then("the response body should contain {string}")
    public void theResponseBodyShouldContain(String expectedText) {
        assertTrue(response.body().contains(expectedText),
                "Response body does not contain '" + expectedText + "': " + response.body());
    }
}