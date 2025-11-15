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

public class UserTests extends BaseTest{

    @Step("Starting : test Add_new_user")
    @Test
    public void Add_new_user() {
       String email = "mahmoud" + System.currentTimeMillis() + "@test.com";
        SignUp signUp = new SignUp("Mahmoud","Saad","Testing Engineer",email,"Test123!");
        LogsUtils.info("Starting test : add_new_user");
        Response response = given().spec(requestSpec)
                .body(signUp)
                .log().body()
                .when().post(Routes.SIGNUP)
                .then().log().all()
                .assertThat().statusCode(201)
                .statusLine(containsString("Created"))
                .body("user.First_name",equalTo(signUp.getFirstName()))
                .body("user.Last_name",equalTo(signUp.getLastName()))
                .body("user.Job_title",equalTo(signUp.getJobTitle()))
                .body("user.email",equalTo(signUp.getEmail()))
                .extract().response();
        savedData.setToken(response.path("accessToken")) ;
        savedData.setUserId(response.path("user.id"));

    }

    @Step("{test}")
    @Test(dataProvider = "ModifyUserData", dataProviderClass = DataProviders.class)
    public void modify_user_with_all_cases(String test ,String TOKEN ,String firstname,String lastname,String jobtitle,String email, String password, int expectedStatus,String expectedStatusString, String expectedMessage) {
        String Email = email + System.currentTimeMillis() + "@test.com";
        SignUp signUp = new SignUp(firstname,lastname,jobtitle,Email,password);

        LogsUtils.info(test);
        Response response = given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .body(signUp)
                .log().body()
                .when().put(Routes.Users+savedData.getUserId())
                .then().log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (expectedMessage.equals("modified Successfully")){
            Assert.assertEquals(response.path("First_name"), signUp.getFirstName());
            Assert.assertEquals(response.path("Last_name"),signUp.getLastName() );
            Assert.assertEquals(response.path("Job_title"), signUp.getJobTitle());
            Assert.assertEquals(response.path("email"), signUp.getEmail());

            savedData.setUserEmail(response.path("email"));}
        else
            Assert.assertEquals(response.asString(),expectedMessage);
    }


    @Step("{test}")
    @Test(dependsOnMethods = "modify_user_with_all_cases" ,dataProvider = "getSpecificUserData", dataProviderClass =DataProviders.class)
    public void get_specific_user_with_all_cases (String test ,String TOKEN, int expectedStatus,String expectedStatusString, String assertion){
        LogsUtils.info(test);
        String route = "";
        if (expectedStatusString.equals("Not Found")){route=Routes.Users+22;}
        else route =Routes.Users+savedData.getUserId();
        Response response = given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .when().get(route)
                .then()
                .log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (assertion.equals("get user successfully")){
            Assert.assertEquals(response.path("email"), savedData.getUserEmail());
            Assert.assertEquals((Integer) response.path("id"), savedData.getUserId()); }
        else
            Assert.assertEquals(response.asString(),assertion);
    }


    @Step("{test}")
    @Test(dependsOnMethods = "get_specific_user_with_all_cases" ,dataProvider = "deleteUser", dataProviderClass =DataProviders.class)
    public void delete_user_with_all_cases (String test ,String TOKEN, int expectedStatus,String expectedStatusString, String assertion){
        LogsUtils.info(test);
        given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .when().delete(Routes.Users+savedData.getUserId())
                .then()
                .log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .body(equalTo(assertion));
    }


    @Step("{test}")
    @Test(dependsOnMethods = "delete_user_with_all_cases" ,dataProvider = "getAllUsersData", dataProviderClass =DataProviders.class)
    public void get_all_users_with_all_cases (String test ,String TOKEN, int expectedStatus,String expectedStatusString, String assertion){
        LogsUtils.info(test);
        Response response = given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .when().get(Routes.Users)
                .then()
                .log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (assertion.equals("all users")){
            Assert.assertEquals(response.jsonPath().getList("").size(),11);
        } else
            Assert.assertEquals(response.asString(),assertion);
    }
    @Step("Starting test: filter_results_of_users")
    @Test (priority = 8)
    public void filter_results_of_users() {
        LogsUtils.info("Starting test: filter_results_of_users");
        given().spec(requestSpec)
                .queryParam("Job_title", "QA Engineer")
                .auth().oauth2(savedData.getToken())
                .when()
                .get(Routes.Users)
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .assertThat().body("size()", equalTo(2))
                .body("Job_title",everyItem(equalTo("QA Engineer")));
    }
}