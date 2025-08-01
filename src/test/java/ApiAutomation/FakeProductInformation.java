package ApiAutomation;

import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class FakeProductInformation {
    @Test
    public void validateProductInformation() {
        // to be able to do Api automation you need

        RestAssured.baseURI = "https://fakestoreapi.com";
        RestAssured.basePath = "products/1";
        //given is all about precondition(preparation for call)
        Response response = RestAssured.given().header("Accept", "application/json")
                //when is all about action that you can take with http method
                .when().get()
                //it means give me body on my console and validate status code is 200
                .then().log().body().statusCode(200).extract().response();

        // converting Json object to java code - DESERIALIZATION
        // we have 3 way of deserialization
        // 1 type Ref Conversion
        // this line is all about deserialization(Converting Json Object to Java Code (Map)
        Map<String, Object> deserializedResponse = response.as(new TypeRef<Map<String, Object>>() {
        });
        System.out.println(deserializedResponse);

        Assert.assertEquals(deserializedResponse.get("id"), 1);
        Assert.assertEquals(deserializedResponse.get("title"), "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops");
        Assert.assertEquals(deserializedResponse.get("price"), 109.95);
        Assert.assertTrue(deserializedResponse.get("description").toString().contains("Your perfect"));
        Assert.assertEquals(deserializedResponse.get("category"), "men's clothing");
        Assert.assertEquals(deserializedResponse.get("image"), "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg");

        Map<String, Object> rating = (Map<String, Object>) deserializedResponse.get("rating");

        Assert.assertEquals(rating.get("rate"), 3.9);
        Assert.assertEquals(rating.get("count"), 120);
    }
}