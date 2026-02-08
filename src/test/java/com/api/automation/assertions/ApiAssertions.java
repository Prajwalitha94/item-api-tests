package com.api.automation.assertions;

import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;

public class ApiAssertions {

    public static void status(Response r,int code){
        r.then().statusCode(code);
    }

    public static void name(Response r,String name){
        r.then().body("name", equalTo(name));
    }
}