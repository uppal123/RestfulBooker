package org.zupee.RA_Basics;

import io.restassured.RestAssured;

import java.util.Scanner;

import static io.restassured.RestAssured.given;

public class RA_Basics {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        System.out.println("Enter pincode: ");
        String pincode = sc.nextLine();

        RestAssured
                .given()
                   .baseUri("https://api.zippopotam.us")
                   .basePath("/IN/" +pincode)
                .when()
                   .get()
                .then()
                    .log().all().statusCode(200);
    }
}
