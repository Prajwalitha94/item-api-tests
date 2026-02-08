package com.api.automation.context;

import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    public Response response;
    public String objectId;
    public Map<String,Object> payload = new HashMap<>();
}

