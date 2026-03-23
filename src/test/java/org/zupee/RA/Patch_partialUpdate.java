package org.zupee.RA;

import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Patch_partialUpdate {

    RequestSpecification r ;
    Response response;
    ValidatableResponse vr;

    @Test
    @Description("Verify the partial update")
    public void patch(){
        String token = "234d717faac0f94";
        String payload = "{\n" +
                "  \"firstname\": \"Shikha\"\n" +
                "}";
        String bookingId = "2729";

        r = RestAssured.given().baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking" +bookingId);
        r.contentType(ContentType.JSON);
        r.header("Cookie","token=" +token);
        r.body(payload).log().all();

        response = r.when().patch();

        vr = response.then().log().all().statusCode(201);


    }
}
