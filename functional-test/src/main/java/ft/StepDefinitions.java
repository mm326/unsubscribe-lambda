package ft;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.io.IOException;

import static io.restassured.RestAssured.given;

public class StepDefinitions {
    private Response response;

    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        response.then()
                .statusCode(expectedStatusCode);
    }

    @When("I send a PUT request to {string}")
    public void iSendAPOSTRequestToWithTheBody(String endpoint) throws InterruptedException {
            response = given()
                    .put()
                    .then()
                    .extract()
                    .response();
    }
}
