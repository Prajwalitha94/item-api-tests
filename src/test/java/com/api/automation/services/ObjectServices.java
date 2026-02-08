package com.api.automation.services;

import com.api.automation.client.ApiClient;
import io.restassured.response.Response;

public class ObjectService {

    private ApiClient client;

    public ObjectService(ApiClient client){
        this.client = client;
    }

    public Response create(Object payload){
        return client.post(payload);
    }

    public Response get(String id){
        return client.get(id);
    }

    public Response list(){
        return client.getAll();
    }

    public Response delete(String id){
        return client.delete(id);
    }
}

