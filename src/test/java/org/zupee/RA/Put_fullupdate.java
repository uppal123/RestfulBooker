package org.zupee.RA;

import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Put_fullupdate {
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    @Description("Verify the Full update")
    public void put(){
        String token = "234d717faac0f94";
        String bookingid = "2729";
        String payload = "{\n" +
                "    \"firstname\" : \"Poojjaa\",\n" +
                "    \"lastname\" : \"Uppal\",\n" +
                "    \"totalprice\" : 2000,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2025-03-14\",\n" +
                "        \"checkout\" : \"2025-03-15\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : [\"Breakfast\", \"Lunch\"]\n" +
                "}";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" +bookingid);
        r.contentType(ContentType.JSON);
        r.header("Cookie", "token=" + token);
        r.body(payload).log().all();

        response = r.when().put();

        vr = response.then().log().all().statusCode(200);

    }

}
