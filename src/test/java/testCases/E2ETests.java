package testCases;

import endpoints.Routes;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.Courses;
import pojo.Login;
import pojo.SignUp;
import utils.LogsUtils;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class E2ETests extends BaseTest{
    SignUp signUp;

    @Step("Starting test : register_new_user ")
    @Test
    public void register_new_user() {
        String email = "mahmoud" + System.currentTimeMillis() + "@test.com";
        signUp = new SignUp("Mahmoud","Saad","Testing Engineer",email,"Test123!");
        LogsUtils.info("starting test : register_new_user");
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

        savedData.setUserEmail(response.path("user.email"));

    }

    @Step("Starting test : Login_with_valid_email_password ")
    @Test(dependsOnMethods = "register_new_user")
    public void Login_with_valid_email_password() {
        LogsUtils.info("starting test : Login_with_valid_email_password ");
        Login login = new Login(savedData.getUserEmail(), "Test123!");
        Response response = given().baseUri(Routes.BASE_URL)
                .contentType(ContentType.JSON)
                .body(login)
                .when().post(Routes.LOGIN)
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .body("user.First_name",equalTo(signUp.getFirstName()))
                .body("user.Last_name",equalTo(signUp.getLastName()))
                .body("user.Job_title",equalTo(signUp.getJobTitle()))
                .body("user.email",equalTo(signUp.getEmail()))
                .extract().response();
        savedData.setToken(response.path("accessToken")) ;
        savedData.setUserId(response.path("user.id"));
    }

    @Step("Starting test : Adding_new_Course ")
    @Test(dependsOnMethods = "Login_with_valid_email_password")
    public void Adding_new_Course() {
        LogsUtils.info("starting test : Adding_new_Course ");
        Courses courses = new Courses("Rest Assured Course","Full RestAssured Course from zero in arabic","automation","java");

        Response response= given().spec(requestSpec)
                .auth().oauth2(savedData.getToken())
                .body(courses)
                .when().post(Routes.Courses)
                .then().log().all()
                .assertThat().statusCode(201)
                .statusLine(containsString("Created"))
                .extract().response();
            Assert.assertEquals(response.path("title"),courses.getTitle());
            savedData.setCourseId(response.path("id"));
    }

    @Step("Starting test : modifying_Course ")
    @Test(dependsOnMethods = "Adding_new_Course")
    public void modifying_Course() {
        LogsUtils.info("starting test : modifying_Course ");
        Courses courses = new Courses("modified Rest Assured Course","modified Full RestAssured Course from zero in arabic","modified automation","modified java");

        Response response= given().spec(requestSpec)
                .auth().oauth2(savedData.getToken())
                .body(courses)
                .when().put(Routes.Courses+savedData.getCourseId())
                .then().log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .extract().response();
        Assert.assertEquals(response.path("title"),courses.getTitle());
        Assert.assertEquals(response.path("describtion"),courses.getDescribtion());
        Assert.assertEquals(response.path("type"),courses.getType());
        Assert.assertEquals(response.path("language"),courses.getLanguage());
    }

    @Step("Starting test : delete_course ")
    @Test(dependsOnMethods = "modifying_Course" )
    public void delete_course (){
        LogsUtils.info("starting test : delete_Course ");
        given().spec(requestSpec)
                .auth().oauth2(savedData.getToken())
                .when().delete(Routes.Courses+savedData.getCourseId())
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .body(equalTo("{}"));
    }

    @Step("Starting test : get_all_courses ")
    @Test(dependsOnMethods = "delete_course" )
    public void get_all_courses (){
        LogsUtils.info("starting test : get_all_courses ");
        given().spec(requestSpec)
                .auth().oauth2(savedData.getToken())
                .when().get(Routes.Courses)
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .body("title",hasItems("Manual Testing Bootcamp","Selenium course","Postman course","Cypress course","Cucumber course","Appium course","playwright course","Rest Assured Course"))
                .body("title",hasSize(8));
        }

    @Step("Starting test : delete_user ")
    @Test(dependsOnMethods = "get_all_courses" )
    public void delete_user (){
        LogsUtils.info("starting test : delete_user ");
        given().spec(requestSpec)
                .auth().oauth2(savedData.getToken())
                .when().delete(Routes.Users+savedData.getUserId())
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .body(equalTo("{}"));
    }

    }






