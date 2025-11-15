package testCases;

import endpoints.Routes;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.Login;
import utils.DataProviders;
import utils.LogsUtils;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

public class LoginTests extends BaseTest {

    @Step("{test}")
    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
    public void Login_With_All_Cases(String test, String email, String password, int expectedStatus, String expectedStatusString, String expectedMessage) {
        Login login = new Login(email, password);
        LogsUtils.info(test);
       Response response = given().spec(requestSpec)
                .body(login)
                .log().body()
                .when().post(Routes.LOGIN)
                .then().log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (expectedMessage.equals("logged in successfully")){
            Assert.assertEquals(response.path("user.First_name"), "Mahmoud");
            Assert.assertEquals(response.path("user.Last_name"), "Saad");
            Assert.assertEquals(response.path("user.Job_title"), "QA Engineer");
            Assert.assertEquals(response.path("user.email"), login.getEmail());}
        else
            Assert.assertEquals(response.asString(),expectedMessage);
        }


}