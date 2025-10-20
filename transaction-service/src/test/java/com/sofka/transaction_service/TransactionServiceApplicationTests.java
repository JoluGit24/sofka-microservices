package com.sofka.transaction_service;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MySQLContainer;

import static org.hamcrest.MatcherAssert.assertThat;

@SpringBootTest (webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWireMock(port = 0)
class TransactionServiceApplicationTests {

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
	void saveAccountTransaction() {
        String jsonRequestAccount = """
                {
                    "accountNumber": "002457854256",
                    "accountType": "Corriente",
                    "initialBalance": 30.0,
                    "status": true,
                    "customerId": 1
                }
                """;
        Integer accountId = RestAssured.given()
                .contentType("application/json")
                .body(jsonRequestAccount)
                .when()
                .post("/cuentas")
                .then()
                .statusCode(201)
                .extract()
                .path("accountId");


        String jsonRequestTransaction = """
                {
                    "value": 98.50,                    
                    "accountId":""" + accountId + """
                }
                """;
        String responseBodyString = RestAssured.given()
                .contentType("application/json")
                .body(jsonRequestTransaction)
                .when()
                .post("/movimientos")
                .then()
                .statusCode(201)
                .log().all()
                .extract()
                .body()
                .asString();

        JsonPath json = new JsonPath(responseBodyString);
        assertThat(json.getString("message"), Matchers.is("Movimiento grabado exitosamente"));
        assertThat(json.getInt("transactionId"), Matchers.greaterThan(0));

	}

}
