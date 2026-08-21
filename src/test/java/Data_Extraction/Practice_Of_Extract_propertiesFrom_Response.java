package Data_Extraction;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;


public class Practice_Of_Extract_propertiesFrom_Response {

    public static Response resp;

    @BeforeClass
    public void getData() {

        baseURI = "https://front-services.selsmart.in";

        resp = given()
                .when()
                .get("api/v1/fetch-user/2");

        System.out.println(resp.asPrettyString());
    }

    @Test(priority = 1)
    public void GettingStatuscode_method() {
        int statuscode = resp.statusCode();
        System.out.println("output of status code: " + statuscode);
        Assert.assertEquals(statuscode, 200);
    }

    @Test(priority = 2)
    public void Getting_status_line_method() {
        String stsline = resp.statusLine();
        System.out.println("Output of status line : " + stsline);
    }

    @Test(priority = 3)
    public void Getting_Response_time_method() {
        long time = resp.time();
        System.out.println("Output of response time: " + time);
    }

    @Test(priority = 4)
    public void Getting_Response_time_in_unit_method() {
        long timeInUnit = resp.getTimeIn(TimeUnit.SECONDS);
        System.out.println("Output of Time in unit: " + timeInUnit);
    }

    @Test(priority = 5)
    public void Getting_all_headers_method() {
        String headers = resp.getHeader("Content-Type");
        System.out.println("Output of headers: " + headers);
    }
}

