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
                    .addQueryParam("key", System.getenv("API_KEY"))
                    .addFilter(RequestLoggingFilter.logRequestTo(log))   //for request log
                    .addFilter(ResponseLoggingFilter.logResponseTo(log)) //For response log
                    .setContentType(ContentType.JSON)
                    .build();
            return req;
        }
        return req;
    }
    public static String global_Variable(String baseurl) throws IOException {

        Properties prop = new Properties();
        try (InputStream input = getClass()
        .getClassLoader()
        .getResourceAsStream("global.properties")) {

            if (input == null) {
        throw new RuntimeException("global.properties file not found");
    }

    prop.load(input);
}
        return prop.getProperty("baseurl");
    }

    public String getJsonPath(Response response, String key)
    {
        String resp = response.asString();
        JsonPath js =new JsonPath(resp);
        return js.get(key).toString();
    }

}
