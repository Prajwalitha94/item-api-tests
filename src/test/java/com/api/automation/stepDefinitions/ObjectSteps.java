package com.api.automation.stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import java.util.Map;
import com.api.automation.context.*;
import com.api.automation.services.*;
import com.api.automation.client.*;
import com.api.automation.assertions.*;

public class ObjectSteps {

    private ScenarioContext context;
    private ObjectService service;

    public ObjectSteps(ScenarioContext context){
        this.context=context;
        this.service=new ObjectService(new ApiClient());
    }

    @Given("an item with name {string}")
    public void name(String n){
        context.payload.put("name",n);
    }

    @And("CPU model {string}")
    public void cpu(String c){
        context.payload.put("data", Map.of("CPU model",c));
    }

    @And("price {string}")
    public void price(String p){
        ((Map)context.payload.get("data")).put("price",p);
    }

    @When("the request to add the item is made")
    public void create(){
        context.response=service.create(context.payload);
        context.objectId=context.response.jsonPath().getString("id");
    }

    @When("I request the item by id")
    public void get(){
        context.response=service.get(context.objectId);
    }

    @When("I request all objects")
    public void list(){
        context.response=service.list();
    }

    @Then("response status should be {int}")
    public void status(int code){
        ApiAssertions.status(context.response,code);
    }

    @And("the item name should be {string}")
    public void verify(String name){
        ApiAssertions.name(context.response,name);
    }

    @Then("error message should contain {string}")
    public void errorMessageShouldContain(String expectedMessage) {
        String actualMessage = context.response.jsonPath().getString("error");
        assert actualMessage != null : "Error field is missing in response";
        assert actualMessage.contains(expectedMessage) :
                "Expected error message to contain '" + expectedMessage + "' but got '" + actualMessage + "'";
    }

    @When("I request invalid id")
    public void requestInvalidId() {
        String invalidId = "non-existing-id-12345";
        context.response = service.get(invalidId);
    }
}
