package org.zupee.Asserts;
import io.restassured.response.Response;
import org.testng.Assert;

//import static org.assertj.core.api.Assertions.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.testng.Assert.assertEquals;



public class AssertActions {
    public void verifyResponseBody(String actual, String expected, String description){
         assertEquals(actual, expected, description);
    }

    public void verifyResponseBody(int actual, int expected,String description){
        assertEquals(actual, expected, description);
    }

    public void verifyStatusCode(Response response, Integer expected){
        assertEquals(response.getStatusCode(),expected);
    }

//    public void verifyStringKey(String keyExpect, String keyActual){
//        assertThat(keyExpect).isNotNull().isNotBlank();
//        assertThat(keyExpect).isEqualTo(keyActual);
//    }
//
//     public void verifyStringKeyNotNull(String keyExpect){
//        assertThat(keyExpect).isNotNull();
//     }

}
