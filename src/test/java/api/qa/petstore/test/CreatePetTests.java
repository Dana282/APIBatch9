package api.qa.petstore.test;

import api.qa.petstore.endpoint.EP_CreatePet;
import org.testng.annotations.Test;

public class TST_CreatePet {

    @Test
    public void validatePetCreation(){
        EP_CreatePet epCreatePet = new EP_CreatePet();
        epCreatePet.validateCreationOfPet("550", "HelloKitty", "Available");
    }
}
