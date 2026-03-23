package org.zupee.Base;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeTest;
import org.zupee.Asserts.AssertActions;
import org.zupee.RA.modules.PayloadManager;

public class BaseTest {

    public RequestSpecification r;
    public Response response;
    public ValidatableResponse vr;
    public AssertActions assertActions;
    public PayloadManager payloadManager;
    //public JsonPath jsonPath;


    @BeforeTest
    public void setUp(){
        
    }
}
