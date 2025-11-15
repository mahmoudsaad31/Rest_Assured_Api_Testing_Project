package testCases;

import endpoints.Routes;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.Courses;
import pojo.Login;
import utils.DataProviders;
import utils.LogsUtils;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CoursesTests extends BaseTest{

    @Step("Starting test : Login_with_valid_email_password ")
    @Test (testName = "preCondition")
    public void Login_with_valid_email_password() {
        LogsUtils.info("Starting test : Login_with_valid_email_password ");
        Login login = new Login("mahmoudsaad@gmail.com", "Test123!");
        Response response = given().baseUri(Routes.BASE_URL)
                .contentType(ContentType.JSON)
                .body(login)
                .when().post(Routes.LOGIN)
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .statusLine(containsString("OK"))
                .body("user.First_name", equalTo("Mahmoud"))
                .body("user.Last_name", equalTo("Saad"))
                .body("user.Job_title", equalTo("QA Engineer"))
                .body("user.email", equalTo(login.getEmail()))
                .extract().response();
        savedData.setToken(response.path("accessToken"));
    }

    @Step("{test}")
    @Test(dependsOnMethods = "Login_with_valid_email_password", dataProvider = "CoursesData", dataProviderClass = DataProviders.class )
    public void Adding_new_Course_with_all_cases(String test ,String TOKEN,String title,String describtion,String type, String language, int expectedStatus,String expectedStatusString, String assertion) {
        LogsUtils.info(test);
        Courses courses = new Courses(title,describtion,type,language);

       Response response= given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .body(courses)
                .when().post(Routes.Courses)
                .then().log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

       if (assertion.equals("Rest Assured Course")){
           Assert.assertEquals(response.path("title"),courses.getTitle());
           savedData.setCourseId(response.path("id")); }
       else
           Assert.assertEquals(response.asString(),assertion);
    }

    @Step("{test}")
    @Test(dependsOnMethods = "Adding_new_Course_with_all_cases", dataProvider = "modifyCoursesData", dataProviderClass = DataProviders.class )
    public void modifying_Course_with_all_cases(String test ,String TOKEN,String title,String describtion,String type, String language, int expectedStatus,String expectedStatusString, String assertion) {
        LogsUtils.info(test);
        Courses courses = new Courses(title,describtion,type,language);

        Response response= given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .body(courses)
                .when().put(Routes.Courses+savedData.getCourseId())
                .then().log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (assertion.equals("modified Rest Assured Course")){
            Assert.assertEquals(response.path("title"),courses.getTitle());
            savedData.setCourseId(response.path("id")); }
        else
            Assert.assertEquals(response.asString(),assertion);
    }

    @Step("{test}")
    @Test(dependsOnMethods = "modifying_Course_with_all_cases" ,dataProvider = "getSpecificCourseData", dataProviderClass =DataProviders.class)
    public void get_specific_course_with_all_cases (String test ,String TOKEN, int expectedStatus,String expectedStatusString, String assertion){
        LogsUtils.info(test);
        String route = "";
        if (expectedStatusString.equals("Not Found")){route=Routes.Courses+22;}
        else route =Routes.Courses+savedData.getCourseId();
        Response response = given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .log().all()
                .when().get(route)
                .then()
                .log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (assertion.equals("modified Rest Assured Course")){
            Assert.assertEquals(response.path("title"),assertion);
            Assert.assertEquals((Integer) response.path("id"),savedData.getCourseId());}
        else
            Assert.assertEquals(response.asString(),assertion);
    }

    @Step("{test} ")
    @Test(dependsOnMethods = "get_specific_course_with_all_cases" ,dataProvider = "deleteCourse", dataProviderClass =DataProviders.class)
    public void delete_course_with_all_cases (String test ,String TOKEN, int expectedStatus,String expectedStatusString, String assertion){
        LogsUtils.info(test);
        given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .log().all()
                .when().delete(Routes.Courses+savedData.getCourseId())
                .then()
                .log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .body(equalTo(assertion));
    }



    @Step("{test} ")
    @Test(dependsOnMethods = "delete_course_with_all_cases" ,dataProvider = "getAllCoursesData", dataProviderClass =DataProviders.class)
    public void get_all_courses_with_all_cases (String test ,String TOKEN, int expectedStatus,String expectedStatusString, String assertion){
        LogsUtils.info(test);
        Response response = given().spec(requestSpec)
                .auth().oauth2(savedData.getToken(TOKEN))
                .when().get(Routes.Courses)
                .then()
                .log().all()
                .assertThat().statusCode(expectedStatus)
                .statusLine(containsString(expectedStatusString))
                .extract().response();

        if (assertion.equals("all courses")){
            Assert.assertTrue(response.asString().contains("Manual Testing Bootcamp"));
            Assert.assertTrue(response.asString().contains("Selenium course"));
            Assert.assertTrue(response.asString().contains("Postman course"));
            Assert.assertTrue(response.asString().contains("Cypress course"));
            Assert.assertTrue(response.asString().contains("Cucumber course"));
            Assert.assertTrue(response.asString().contains("Appium course"));
            Assert.assertTrue(response.asString().contains("playwright course"));
            Assert.assertTrue(response.asString().contains("Rest Assured Course"));
            Assert.assertEquals(response.jsonPath().getList("").size(),8);
        }
        else
            Assert.assertEquals(response.asString(),assertion);
    }

}

