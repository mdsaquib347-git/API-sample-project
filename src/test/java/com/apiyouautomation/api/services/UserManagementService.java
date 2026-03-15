package com.apiyouautomation.api.services;

import io.restassured.response.Response;

public class UserManagementService extends BaseService {
    private static final String BASE_PATH = "/api/users/";

    /*
     * when ever iam going to call get prpofile i will set the topken to the header
     */
    public Response getProfile(String token) {
        setToken(token);
        return getRequest(BASE_PATH + "profile");
    }

    public Response updateProfile(String token , Object payload) {
        setToken(token);
        return putRequest(payload ,BASE_PATH + "profile");
    }
    
}
