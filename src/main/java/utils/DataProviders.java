package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class DataProviders {
    @DataProvider(name = "RegisterData")
    public static Object[][] getRegisterData() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String filePath = "src/test/resources/testdata/RegisterData.json";
        List<Map<String, Object>> data = objectMapper.readValue(new File(filePath), new TypeReference<>() {
        });

        Object[][] dataProvider = new Object[data.size()][9];
        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> entry = data.get(i);
            dataProvider[i][0] = entry.get("test");
            dataProvider[i][1] = entry.get("First_name");
            dataProvider[i][2] = entry.get("Last_name");
            dataProvider[i][3] = entry.get("Job_title");
            dataProvider[i][4] = entry.get("email");
            dataProvider[i][5] = entry.get("password");
            dataProvider[i][6] = entry.get("expectedStatus");
            dataProvider[i][7] = entry.get("expectedStatusString");
            dataProvider[i][8] = entry.get("expectedMessage");
        }
        return dataProvider;
    }

    @DataProvider(name = "LoginData")
    public static Object[][] getLoginData() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String filePath = "src/test/resources/testdata/LoginData.json";
        List<Map<String, Object>> data = objectMapper.readValue(new File(filePath), new TypeReference<>() {
        });

        Object[][] dataProvider = new Object[data.size()][6];
        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> entry = data.get(i);
            dataProvider[i][0] = entry.get("test");
            dataProvider[i][1] = entry.get("email");
            dataProvider[i][2] = entry.get("password");
            dataProvider[i][3] = entry.get("expectedStatus");
            dataProvider[i][4] = entry.get("expectedStatusString");
            dataProvider[i][5] = entry.get("expectedMessage");
        }
        return dataProvider;
    }

    @DataProvider(name = "ModifyUserData")
    public static Object[][] ModifyuserData() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String filePath = "src/test/resources/testdata/ModifyUserData.json";
        List<Map<String, Object>> data = objectMapper.readValue(new File(filePath), new TypeReference<>() {
        });
        Object[][] dataProvider = new Object[data.size()][10];
        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> entry = data.get(i);
            dataProvider[i][0] = entry.get("test");
            dataProvider[i][1] = entry.get("TOKEN");
            dataProvider[i][2] = entry.get("First_name");
            dataProvider[i][3] = entry.get("Last_name");
            dataProvider[i][4] = entry.get("Job_title");
            dataProvider[i][5] = entry.get("email");
            dataProvider[i][6] = entry.get("password");
            dataProvider[i][7] = entry.get("expectedStatus");
            dataProvider[i][8] = entry.get("expectedStatusString");
            dataProvider[i][9] = entry.get("expectedMessage");
        }
        return dataProvider;
    }

    @DataProvider(name = "CoursesData")
    public static Object[][] addCoursesData() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String filePath = "src/test/resources/testdata/CoursesData.json";
        List<Map<String, Object>> data = objectMapper.readValue(new File(filePath), new TypeReference<>() {
        });
        Object[][] dataProvider = new Object[data.size()][9];
        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> entry = data.get(i);
            dataProvider[i][0] = entry.get("test");
            dataProvider[i][1] = entry.get("TOKEN");
            dataProvider[i][2] = entry.get("title");
            dataProvider[i][3] = entry.get("describtion");
            dataProvider[i][4] = entry.get("type");
            dataProvider[i][5] = entry.get("language");
            dataProvider[i][6] = entry.get("expectedStatus");
            dataProvider[i][7] = entry.get("expectedStatusString");
            dataProvider[i][8] = entry.get("assertion");
        }
        return dataProvider;
    }

    @DataProvider(name = "modifyCoursesData")
    public static Object[][] modifyCoursesData() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String filePath = "src/test/resources/testdata/ModifyCourseData.json";
        List<Map<String, Object>> data = objectMapper.readValue(new File(filePath), new TypeReference<>() {
        });
        Object[][] dataProvider = new Object[data.size()][9];
        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> entry = data.get(i);
            dataProvider[i][0] = entry.get("test");
            dataProvider[i][1] = entry.get("TOKEN");
            dataProvider[i][2] = entry.get("title");
            dataProvider[i][3] = entry.get("describtion");
            dataProvider[i][4] = entry.get("type");
            dataProvider[i][5] = entry.get("language");
            dataProvider[i][6] = entry.get("expectedStatus");
            dataProvider[i][7] = entry.get("expectedStatusString");
            dataProvider[i][8] = entry.get("assertion");
        }
        return dataProvider;
    }

    @DataProvider(name = "getSpecificCourseData")
    public Object[][] getSpecificCoursesData() {
        return new Object[][] {
                {"test getting specific course with valid token", "valid", 200,"OK","modified Rest Assured Course"},
                {"test getting not existing course with valid token", "valid", 404,"Not Found","{}"},
                {"test getting specific course with invalid token", "invalid", 401,"Unauthorized","\"invalid token\""},
                {"test getting specific course with empty token", "empty", 401,"Unauthorized","\"Missing token\""},
                {"test getting specific course with expired token", "expired", 401,"Unauthorized","\"jwt expired\""}
        };
    }

    @DataProvider(name = "getAllCoursesData")
    public Object[][] getCoursesData() {
        return new Object[][] {
                {"test getting All courses with valid token", "valid", 200,"OK","all courses"},
                {"test getting All courses with invalid token", "invalid", 401,"Unauthorized","\"invalid token\""},
                {"test getting All courses with empty token", "empty", 401,"Unauthorized","\"Missing token\""},
                {"test getting All courses with expired token", "expired", 401,"Unauthorized","\"jwt expired\""}
        };
    }

    @DataProvider(name = "deleteCourse")
    public Object[][] deleteCourse() {
        return new Object[][] {
                {"test deleting course with valid token", "valid", 200,"OK","{}"},
                {"test deleting unexisting course with valid token", "valid", 404,"Not Found","{}"},
                {"test deleting course with invalid token", "invalid", 401,"Unauthorized","\"invalid token\""},
                {"test deleting course with empty token", "empty", 401,"Unauthorized","\"Missing token\""},
                {"test deleting course with expired token", "expired", 401,"Unauthorized","\"jwt expired\""}
        };
    }

    @DataProvider(name = "getSpecificUserData")
    public Object[][] getSpecificUserData() {
        return new Object[][] {
                {"test getting specific User with valid token", "valid", 200,"OK","get user successfully"},
                {"test getting not existing User with valid token", "valid", 404,"Not Found","{}"},
                {"test getting specific User with invalid token", "invalid", 401,"Unauthorized","\"invalid token\""},
                {"test getting specific User with empty token", "empty", 401,"Unauthorized","\"Missing token\""},
                {"test getting specific User with expired token", "expired", 401,"Unauthorized","\"jwt expired\""}
        };
    }

    @DataProvider(name = "getAllUsersData")
    public Object[][] getAllUsersData() {
        return new Object[][] {
                {"test getting All Users with valid token", "valid", 200,"OK","all users"},
                {"test getting All Users with invalid token", "invalid", 401,"Unauthorized","\"invalid token\""},
                {"test getting All Users with empty token", "empty", 401,"Unauthorized","\"Missing token\""},
                {"test getting All Users with expired token", "expired", 401,"Unauthorized","\"jwt expired\""}
        };
    }

    @DataProvider(name = "deleteUser")
    public Object[][] deleteUser() {
        return new Object[][] {
                {"test deleting User with valid token", "valid", 200,"OK","{}"},
                {"test deleting unexisting User with valid token", "valid", 404,"Not Found","{}"},
                {"test deleting User with invalid token", "invalid", 401,"Unauthorized","\"invalid token\""},
                {"test deleting User with empty token", "empty", 401,"Unauthorized","\"Missing token\""},
                {"test deleting User with expired token", "expired", 401,"Unauthorized","\"jwt expired\""}
        };
    }


}
