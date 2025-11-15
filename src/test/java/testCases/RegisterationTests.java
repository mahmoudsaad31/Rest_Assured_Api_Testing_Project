package testCases;

import endpoints.Routes;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.SignUp;
import utils.DataProviders;
import utils.LogsUtils;


import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RegisterationTests extends BaseTest {

    @Step("{test}")
    @Test(dataProvider = "RegisterData", dataProviderClass = DataProviders.class)
    public void register_With_All_invalid_Cases(String test ,String firstname,String lastname,String jobtitle,String email, String password, int expectedStatus,String expectedStatusString, String expectedMessage) {
        SignUp signUp = new SignUp(firstname,lastname,jobtitle,email,password);

        LogsUtils.info(test);
       Response response = given().spec(requestSpec)
                .body(signUp)
                .log().body()
                .when().post(Routes.SIGNUP)
                .then().log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

            Assert.assertEquals(response.asString(),expectedMessage);
    }

    }


