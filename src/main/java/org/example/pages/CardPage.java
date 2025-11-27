package org.example.pages;

import io.restassured.response.Response;
import org.example.config.TrelloConfig;
import org.springframework.stereotype.Component;

@Component
    public class CardPage extends BasePage {

        public CardPage(TrelloConfig config) {
            super(config);
        }

        public Response createCard(String listId, String name) {
            return baseRequest()
                    .queryParam("idList", listId)
                    .queryParam("name", name)
                    .post("/cards");
        }

        public Response updateCardName(String cardId, String newName) {
            return baseRequest()
                    .queryParam("name", newName)
                    .put("/cards/{id}", cardId);
        }

        public Response deleteCard(String cardId) {
            return baseRequest()
                    .delete("/cards/{id}", cardId);
        }
    }

