package com.api.automation.hooks;

import io.cucumber.java.After;
import com.api.automation.context.ScenarioContext;
import com.api.automation.services.ObjectService;
import com.api.automation.client.ApiClient;

public class TestHooks {

    private ScenarioContext context;
    private ObjectService service;

    public TestHooks(ScenarioContext context){
        this.context=context;
        this.service=new ObjectService(new ApiClient());
    }

    @After
    public void cleanup(){
        if(context.objectId!=null){
            service.delete(context.objectId);
        }
    }
}
