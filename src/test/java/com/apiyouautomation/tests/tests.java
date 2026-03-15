package com.apiyouautomation.tests;

import org.junit.jupiter.api.Test;
import org.testng.Assert;
import org.testng.annotations.Listeners;

import com.apiyouautomation.api.services.AuthService;
import com.apiyouautomation.api.services.UserManagementService;
import com.apiyouautomation.models.request.LoginRequest;
import com.apiyouautomation.models.request.SignUpRequest;
import com.apiyouautomation.models.request.UpdateResquest;
import com.apiyouautomation.models.response.LoginResponse;
import com.apiyouautomation.models.response.UserProfileResponse;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
// import io.restassured.response.Response;


@Listeners(com.apiyouautomation.api.listeners.TestListeners.class)
public class tests {

    @Test
    public void loginTest() {

        LoginRequest loginRequest = new LoginRequest("disha123456", "disha123");
        AuthService authService = new AuthService();
        Response response = authService.loginUser(loginRequest);

        System.out.println(response.asPrettyString());

        LoginResponse loginResponse = response.as(LoginResponse.class); // .class creating the obj
        // converting json to the java object ,,  as method 

        System.out.println("The token is " + loginResponse.getToken());
        System.out.println("The Boss Name is " + loginResponse.getUsername());
        
                        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }
    
    // @Test
    public void creatAccount() {
        SignUpRequest signUpRequest = new SignUpRequest.Builder().firstName("disha").email("jack@gamil.com").lastName("Bhatt").mobileNumber("1234567890")
        .password("disha123").userName("disha123456").Build();
        /*
         * Bhai the concept here is we create a static class then 
         * in that for the naming convention and not to forget many feilds iam creating like this becz it gives automatic suggestions here you know 
         * then
         * in that methods to assign the vlaues when i create obj internally
         * then i created build method that will pass all this values internally to the signup request 
         * to the getters and the setters 
         * this is the concept here 
         */

         AuthService authService = new AuthService();
         Response response = authService.signUp(signUpRequest);
         System.out.println(response.asPrettyString());
    }

    // @Test
    public void f2() {
        AuthService authService = new AuthService();
        Response response = authService.forgotPassword("mdsaquib347@gmail.com");
        System.out.println(response.asPrettyString());
    }

    // @Test
    public void getProfileFlow() {
        AuthService authService = new AuthService();
        LoginRequest loginRequest = new LoginRequest("saquib", "123456");
        Response response = authService.loginUser(loginRequest);
        LoginResponse loginResponse = response.as(LoginResponse.class);

        System.out.println(loginResponse.getToken());

        UserManagementService userManagementService = new UserManagementService();
        response = userManagementService.getProfile(loginResponse.getToken());

        UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
        System.out.println(userProfileResponse.getUsername());
        System.out.println("BOSS THIS MY RESPONSE" +  response.asPrettyString());

    }

    // @Test
    public void putOpertaion() {
        AuthService authService = new AuthService();
        LoginRequest loginRequest = new LoginRequest("saquib", "123456");
        Response response = authService.loginUser(loginRequest);
        LoginResponse loginResponse = response.as(LoginResponse.class);

        System.out.println("the user details" + response.asPrettyString());
        System.out.println("---------------------------------------------");

        System.out.println(loginResponse.getToken());

        UpdateResquest updateResquest = new UpdateResquest.Builder().firstName("khan").lastName("Bhai").
        email("khan@gmail.com").mobileNumber("1234567890")
        .Build();
        UserManagementService userManagementService = new UserManagementService();
        response = userManagementService.updateProfile(loginResponse.getToken(), updateResquest);

        System.out.println("---------------------after update------------------------");
        System.out.println(response.asPrettyString());

        System.out.println("------------------------ once gain gatting the details ");
        response = authService.loginUser(loginRequest);
        System.out.println("the user details" + response.asPrettyString());

    }
}
