package com.apiyouautomation.api.services;

import io.restassured.response.Response;

public class UserService extends BaseService {
    private static final String BASE_PATH = "/v2/user/";

    public Response createUser(Object data) {
        return postRequest(data, BASE_PATH + "createWithList");
    }
    
    public Response userDatabyName(String name) {
        return getRequest(BASE_PATH + name);
    }

    // public Response loginUserTotheSystem()
}
