package api.qa.petstore.endpoint;

import api.qa.petstore.pojo.PJ_FindMyPet;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import utils.ApiUtils;
import utils.ConfigReader;

public class EP_FindMyPet {
    public void validateFindPetId(String id, String name, String status){
        RestAssured.baseURI = ConfigReader.readProperty("base_url");
        RestAssured.basePath = ConfigReader.readProperty("ep_get_pet_id");
        Response response = RestAssured.given().accept("application/json")
                .contentType("application/json")
                .body(ApiUtils.createPetRequestPayLoad(id, name, status))
                .when().get().then().log().body().statusCode(200).extract().response();

        PJ_FindMyPet deserializeResponse = response.as(PJ_FindMyPet.class);

        Assert.assertEquals(deserializeResponse.getId(), Integer.parseInt(id));
        Assert.assertEquals(deserializeResponse.getName(), name);
        Assert.assertEquals(deserializeResponse.getStatus(), status);
    }

}
