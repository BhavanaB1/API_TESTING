package resourses;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.*;
import java.util.Properties;

//Reusable code will be preset in this class
public class Utils {

    public static RequestSpecification req; //if variable is static, it can shared across all testcases
    public RequestSpecification requestSpecification() throws IOException
    {
        if(req == null) {
            PrintStream log = new PrintStream(new FileOutputStream("Logoutput.txt"));
            req = new RequestSpecBuilder()
                    .setBaseUri(global_Variable("baseurl"))
                    .addQueryParam("key", "qaclick123")
                    .addFilter(RequestLoggingFilter.logRequestTo(log))   //for request log
                    .addFilter(ResponseLoggingFilter.logResponseTo(log)) //For response log
                    .setContentType(ContentType.JSON)
                    .build();
            return req;
        }
        return req;
    }
    public static String global_Variable(String baseurl) throws IOException {

        //In java, there is a class called properties,creating object for that class, so
        //if we have any .properties file extensions it scans and get value from that file
        Properties prop =new Properties();
        FileInputStream Fsi =new FileInputStream("C:\\Users\\karth\\Desktop\\API_Testing\\Intellij_Projects\\APIFramework\\src\\test\\java\\resourses\\global.properties");
        prop.load(Fsi);
        return prop.getProperty("baseurl");
    }

    public String getJsonPath(Response response, String key)
    {
        String resp = response.asString();
        JsonPath js =new JsonPath(resp);
        return js.get(key).toString();
    }

}
