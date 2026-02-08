package com.api.automation.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.api.automation.config.ConfigLoader;

public class ApiClient {

    public Response post(Object body){
        return RestAssured.given()
                .contentType("application/json")
                .body(body)
                .post(ConfigLoader.baseUrl());
    }

    public Response get(String id){
        return RestAssured.given()
                .get(ConfigLoader.baseUrl()+"/"+id);
    }

    public Response getAll(){
        return RestAssured.given()
                .get(ConfigLoader.baseUrl());
    }

    public Response delete(String id){
        return RestAssured.given()
                .delete(ConfigLoader.baseUrl()+"/"+id);
    }
}
