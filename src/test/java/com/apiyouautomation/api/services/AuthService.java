package com.apiyouautomation.api.services;

import java.util.HashMap;

import io.restassured.response.Response;

/*
 * 
 */

public class AuthService extends BaseService{
    /*
     * The number of methods in a services should be the number of the methods on the contracr under one servicese 
     */

    private String BASE_PATH = "/api/auth/";

    public Response loginUser(Object payload) {
        return postRequest(payload, BASE_PATH + "login");
    }

    public Response signUp(Object payload) {
        return postRequest(payload, BASE_PATH + "signup");
    }

    /*
     * Handeling small payload without creating pojo
     */
    public Response forgotPassword(String emailAdress) {

        HashMap<String , String> payload = new HashMap<String , String>();
        payload.put("email", emailAdress);
        return postRequest(payload, BASE_PATH + "signup");
    }

    
}
