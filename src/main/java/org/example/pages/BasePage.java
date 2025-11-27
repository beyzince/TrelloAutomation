package org.example.pages;

import io.restassured.specification.RequestSpecification;
import org.example.config.TrelloConfig;

import static io.restassured.RestAssured.given;

public abstract class BasePage {

        protected final TrelloConfig config;

        protected BasePage(TrelloConfig config) {
            this.config = config;
        }

        protected RequestSpecification baseRequest() {
            return given()
                    .baseUri(config.baseUrl())
                    .queryParam("key", config.apiKey())
                    .queryParam("token", config.token())
                    .log().uri();
        }
    }

