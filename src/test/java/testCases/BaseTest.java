package testCases;

import endpoints.Routes;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import listeners.TestNGListeners;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import pojo.SavedData;

import static io.restassured.RestAssured.given;

@Listeners(TestNGListeners.class)
public class BaseTest {
    RequestSpecification  requestSpec;
    SavedData savedData;

    @BeforeClass()
    public void setup() {
        savedData = new SavedData();

        requestSpec = given()
                .baseUri(Routes.BASE_URL)
                .contentType(ContentType.JSON);

    }
}
