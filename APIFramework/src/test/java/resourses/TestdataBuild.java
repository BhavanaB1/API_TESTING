package resourses;

import pojo.Addplace;
import pojo.location;

import java.util.ArrayList;
import java.util.List;

public class TestdataBuild {

    public Addplace addPlacePayload(String name, String language, String address)
    {
        Addplace ap = new Addplace();
        ap.setAccuracy(50);
        ap.setName(name);
        ap.setPhobe_number("(+91) 983 893 3937");
        ap.setAddress(address);
        ap.setWebsite("http://google.com");
        ap.setLanguage(language);

        List<String> mylist =new ArrayList<String>();
        mylist.add("Shoe park");
        mylist.add("shop");

        ap.setTypes(mylist);

        location l=new location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        ap.setLocation(l);
        return ap;
    }
    public String deleteplacepayload(String place_id)
    {
        return "{\r\n \"place_id\":\""+place_id+"\"\r\n}";
    }

}
