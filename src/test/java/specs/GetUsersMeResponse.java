package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.specification.ResponseSpecification;

import java.util.Stack;

public class GetUsersMeResponse {

     public static ResponseSpecification getUserMe200 = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/get_users_me.json"))
            .build();

}
