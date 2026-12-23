package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static io.restassured.RestAssured.given;
import static junit.framework.TestCase.assertEquals;
import io.restassured.path.json.JsonPath;
import resourses.APIResources;
import resourses.TestdataBuild;
import resourses.Utils;
import java.io.IOException;

public class Stepdefinations extends Utils {

    //Global variables
    RequestSpecification res;
    ResponseSpecification resspec;
    Response response;
    static String place_id;

    TestdataBuild data =new TestdataBuild();

    @Given("Add Place Payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String language, String address) throws IOException {

        res=given().spec(requestSpecification())
                        .body(data.addPlacePayload(name, language, address));

    }

    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String resource, String method) {

        //constructor will be called with value of resource which I pass
        APIResources apiResources = APIResources.valueOf(resource);
        System.out.println(apiResources.getResource());

        resspec = new ResponseSpecBuilder().expectStatusCode(200)
                                                .expectContentType(ContentType.JSON).build();
        if(method.equalsIgnoreCase("POST"))
            response = res.when().post(apiResources.getResource());
        else if (method.equalsIgnoreCase("GET"))
            response = res.when().get(apiResources.getResource());

    }
    @Then("the API call got success with status code {int}")
    public void the_api_call_got_success_with_status_code(Integer int1) {

        assertEquals(200, response.statusCode());
    }

    @Then("{string} in response body is {string}")
    public void in_response_body_is(String key_value, String Expected_value) {

        assertEquals(getJsonPath(response, key_value),Expected_value);

    }
    @Then("verify_place_ID created maps to {string} using {string}")
    public void verify_place_id_created_maps_to_using(String Expectedname, String resource) throws IOException {

        //requestSpec
        place_id = getJsonPath(response,"place_id");
        res = given().spec(requestSpecification()).queryParam("place_id",place_id);
        user_calls_with_http_request(resource,"GET");
        String Actualname = getJsonPath(response, "name");
        assertEquals(Expectedname, Actualname );
    }
    @Given("DeletePlace payload")
    public void delete_place_payload() throws IOException {

        res = given().spec(requestSpecification()).body(data.deleteplacepayload(place_id));
    }

}
