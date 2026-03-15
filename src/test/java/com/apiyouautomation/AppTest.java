package com.apiyouautomation;

import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.Test;
import org.testng.Assert;

import com.apiyouautomation.api.services.UserService;
import com.apiyouautomation.models.request.LoginRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    // @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }

    // @Test //(description = "verify login api is working")
    public void loginTest() {
        
        
        baseURI = "https://petstore.swagger.io";
        RequestSpecification x = RestAssured.given();
        Response y = x.header("accept", "application/json").get("/v2/user/login?username=saquib&password=123");

        System.out.println(y.asPrettyString());

        

        // RestAssured.basePath = "http://64.227.160.186:8080";
        // RequestSpecification x = RestAssured.given();
        // x.header("Content-type","application/json")
        // .body("{\"username\": \"uday1234\", \"password\": \"uday12345\"}").post("/login")


    }

    // @Test
    public void postTest() {
        
        
        // LoginRequest loginRequest = new LoginRequest(2,"james","james", "bond" , "james@123", "1234" , 
        // "1234567890" , 1);
        UserService users = new UserService();
        Response response = users.createUser("[\r\n" + //
                        "  {\r\n" + //
                        "    \"id\": 1,\r\n" + //
                        "    \"username\": \"james\",\r\n" + //
                        "    \"firstName\": \"james\",\r\n" + //
                        "    \"lastName\": \"bond\",\r\n" + //
                        "    \"email\": \"james@123\",\r\n" + //
                        "    \"password\": \"1234\",\r\n" + //
                        "    \"phone\": \"1234567890\",\r\n" + //
                        "    \"userStatus\": 1\r\n" + //
                        "  }\r\n" + //
                        "]");

        // Response response = users.createUser(loginRequest);
        response.then().log();

        // Response res2 = users.userDatabyName("james");

        // System.out.println(res2.asPrettyString());



        System.out.println(response.asPrettyString());
        
    }

    @Test
    public void get() {
        UserService usr = new UserService();
        Response res2 = usr.userDatabyName("jk");
        System.out.println(res2.asPrettyString());



    }
}
