package com.sofka.customer_service;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.testcontainers.containers.MySQLContainer;

import static org.hamcrest.MatcherAssert.assertThat;

@SpringBootTest (webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWireMock(port = 0)
class CustomerServiceApplicationTests {

    @ServiceConnection
    static MySQLContainer mySQLContainer = new MySQLContainer("mysql:8.3.0");

    @LocalServerPort
    private Integer port;

    @BeforeEach
    void setup(){
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    static {
        mySQLContainer.start();
    }

	@Test
	void testSaveCustomer() {
        String jsonRequest = """
                {
                    "name": "Jorge Perez",
                    "gender": "masculino",
                    "age": 30,
                    "identification": "1104874296",
                    "address": "Av 6 de Diciembre - Quito",
                    "phone": "5932068838",
                    "password": "passStrong123",
                    "status": true
                }
                """;
        String responseBodyString = RestAssured.given()
                .contentType("application/json")
                .body(jsonRequest)
                .when()
                .post("/clientes")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .body()
                .asString();

        JsonPath json = new JsonPath(responseBodyString);
        assertThat(json.getString("message"), Matchers.is("Cliente grabado exitosamente"));
        assertThat(json.getInt("customer_id"), Matchers.greaterThan(0));
	}

    @Test
    void testGetAllCustomers() {
        RestAssured.given()
                .when()
                .get("/clientes")
                .then()
                .log().all()
                .statusCode(200)
                .body("$", Matchers.notNullValue());
    }

    @Test
    void testGetCustomerById() {
        String jsonRequest = """
            {
                "name": "Jose Lema",
                "gender": "masculino",
                "age": 28,
                "identification": "1704874297",
                "address": "Amazonas y NNUU",
                "phone": "5932068839",
                "password": "5678",
                "status": true
            }
            """;

        Integer id = RestAssured.given()
                .contentType("application/json")
                .body(jsonRequest)
                .when()
                .post("/clientes")
                .then()
                .statusCode(201)
                .extract()
                .path("customer_id");

        RestAssured.given()
                .when()
                .get("/clientes/" + id)
                .then()
                .log().all()
                .statusCode(200)
                .body("name", Matchers.is("Jose Lema"));
    }

    @Test
    void testUpdateCustomer() {
        String jsonRequest = """
            {
                "name": "Marianela Montalvo",
                "gender": "femenino",
                "age": 35,
                "identification": "1804874298",
                "address": "Amazonas",
                "phone": "5932068840",
                "password": "1235",
                "status": true
            }
            """;

        Integer id = RestAssured.given()
                .contentType("application/json")
                .body(jsonRequest)
                .when()
                .post("/clientes")
                .then()
                .statusCode(201)
                .extract()
                .path("customer_id");

        String updatedJson = """
            {
                "address": "Tarqui",
                "phone": "5932068841",
                "password": "5678",
                "status": false                
            }
            """;

        RestAssured.given()
                .contentType("application/json")
                .body(updatedJson)
                .when()
                .patch("/clientes/" + id)
                .then()
                .log().all()
                .statusCode(200)
                .body(Matchers.containsString("Cliente actualizado exitosamente"));
    }

    @Test
    void testDeleteCustomer() {
        String jsonRequest = """
            {
                "name": "Juan Osorio",
                "gender": "masculino",
                "age": 40,
                "identification": "1904874299",
                "address": "Equinoccial",
                "phone": "5932077777",
                "password": "1233",
                "status": true
            }
            """;

        Integer id = RestAssured.given()
                .contentType("application/json")
                .body(jsonRequest)
                .when()
                .post("/clientes")
                .then()
                .statusCode(201)
                .extract()
                .path("customer_id");

        RestAssured.given()
                .when()
                .delete("/clientes/" + id)
                .then()
                .log().all()
                .statusCode(204);
    }


}
