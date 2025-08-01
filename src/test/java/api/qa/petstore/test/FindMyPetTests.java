package api.qa.petstore.test;

import api.qa.petstore.endpoint.EP_FindMyPet;
import org.testng.annotations.Test;

public class TST_FindMyPet {
    @Test
    public void validatePetInformation() {
        EP_FindMyPet findPetById = new EP_FindMyPet();
        findPetById.validateFindPetId("551", "Aidana's Bobik", "Still Alive");
    }
}