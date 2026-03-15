package com.apiyouautomation.api.services;

import static io.restassured.RestAssured.*;

import com.apiyouautomation.api.filters.LoggingFilters;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/*
 * The purpose of this base service method is 
 * it is the wrapper for the rest assured stuufs and mthods 
 * all the rest assured stuufs and the method of using again and agin we keep it here you know 
 */


public class  BaseService {

    private static final String BASE_URL = "http://64.227.160.186:8080";
    private RequestSpecification requestSpecification;


    // Bhai doing setting up of the filter bhai only done once bhai you know 
    // creating the obj once and attaching once bhai u know 
    static {
        RestAssured.filters(new LoggingFilters());
    }




    public BaseService() {
        requestSpecification = given().baseUri(BASE_URL);
    }

    /*
     * Never add the mthods unless it is required or if needed 
     */
    protected Response postRequest(Object payload, String endpoint) {
        return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
    }
    
    protected void setToken(String token) {
        requestSpecification.header("Authorization", "Bearer "+ token);
    }

    protected Response getRequest(String endpoint) {
        return requestSpecification.get(endpoint);
    }

    protected Response putRequest(Object payload, String endpoint) {
        return requestSpecification.contentType(ContentType.JSON).body(payload).put(endpoint);
    }
}
