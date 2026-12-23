package stepDefinations;
import io.cucumber.java.Before;
import java.io.IOException;

public class Hooks {

    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
        //write a code that will give you place id
        //execute this code only when place id is null
        Stepdefinations sd = new Stepdefinations();
        if (Stepdefinations.place_id == null)
        {
            sd.add_place_payload_with("ArrayHouse", "English", "Beach road");
            sd.user_calls_with_http_request("addPlaceAPI", "POST");
            sd.verify_place_id_created_maps_to_using("ArrayHouse", "getPlaceAPI");
        }
    }

}
