import io.restassured.RestAssured;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.equalTo;
import static specs.GetUsersMeResponse.getUserMe200;


public class RestAssureDZ {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://book-club.qa.guru";
        RestAssured.basePath = "/api/v1";
    }

    RegisterRequestBody registerRequestBody = new RegisterRequestBody("Vadim", "12345");

    @Test
    public void restAshPost () {
        // цепочка вызовов
        // RegisterRequestBody registerRequestBody = new RegisterRequestBody("Vadim", "12345");
        // String name = "Nikita"; - String тип для строки

        RegisterRespondBody responds =
                given().log()
                .all()
                .contentType(JSON)
                .body(registerRequestBody)
                .post("/users/register/")
                .then()
                .log()
                .all()
                .statusCode(201)
                .extract().body().as(RegisterRespondBody.class);

        Assertions.assertEquals("Vadim", responds.username());

    }

    @Test
    public void restAshPost2 () {
        // цепочка вызовов
        given().log()
                .all()
                .contentType(JSON)
                .body(registerRequestBody)
                .post("/auth/token/")
                .then()
                .statusCode(200)
                .log()
                .all();
    };

    @Test
    public void restAshGet () {

        // цепочка вызовов
        given().log()
                .all()
                .auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ0b2tlbl90eXBlIjoiYWNjZXNzIiwiZXhwIjoxNzc2OTc0MTY2LCJpYXQiOjE3NzYzNjkzNjYsImp0aSI6ImU2MTBkNTg2NmJiNTQ5NmM4N2ViYjg5ZmFhMDJhNmNhIiwidXNlcl9pZCI6MjM3MH0.UMPxKHTWXy7j-lc0yMuFPiBxgTEJWgdBxDaxRWzmGiU")
                .contentType(JSON)
                //внимание к методу!!
                .get("/users/me/")
                .then()
                .statusCode(200)
                .spec(getUserMe200)
                .body("username" , equalTo("Vadim"))
              //.body("id" , equalTo(1336))
              //.body("remoteAddr", equalTo("46.138.9.221"))
                .log()
                .all();
    }
    @Test
    public void restAshDel () {
        // цепочка вызовов
        given().log()
                .all()
                .auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ0b2tlbl90eXBlIjoiYWNjZXNzIiwiZXhwIjoxNzc2OTc0MDA3LCJpYXQiOjE3NzYzNjkyMDcsImp0aSI6IjI4YjFmNWYxNWRlMTQ0NTE5ZjBkMWQ0MzkxNTYwMDA0IiwidXNlcl9pZCI6MjM2N30.VE-TlwdzEtIQGqBDxFUbT7060j8ZdRIYGPDSKWI3zmU")
                .contentType(JSON)
                //внимание к методу!!
                .delete("/users/me/")
                .then()
                .statusCode(204)
                .log()
                .all();
    }
}

