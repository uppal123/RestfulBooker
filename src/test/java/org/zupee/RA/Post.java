package org.zupee.RA;

import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import org.testng.annotations.Test;


public class Post {
     RequestSpecification r;
     Response response;
     ValidatableResponse vr;

     @Test
     @Description("Verify the post command")
     public void validCase() {

         String payload = "{\n" +
                 "    \"username\" : \"admin\",\n" +
                 "    \"password\" : \"password123\"\n" +
                 "}";

         r = RestAssured.given();
         r.baseUri("https://restful-booker.herokuapp.com");
         r.basePath("/auth");

         r.contentType(ContentType.JSON);
         r.body(payload).log().all();

         response= r.when().post();

         vr = response.then().log().all().statusCode(200);

     }
}
