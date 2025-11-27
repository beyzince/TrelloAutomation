package tests;


import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.TrelloBoard;
import org.example.model.TrelloList;
import org.example.pages.BoardPage;
import org.example.pages.CardPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@SpringBootTest(classes = TrelloAutomationApplication.class)
    public class TrelloAutomationTest extends AbstractTestNGSpringContextTests {

        private static final Logger logger = LogManager.getLogger(TrelloAutomationTest.class);

        @Autowired
        private BoardPage boardPage;

        @Autowired
        private CardPage cardPage;

        private String boardId;
        private String listId;
        private final List<String> cardIds = new ArrayList<>();

        @BeforeClass
        public void setup() {
            cardIds.clear();
        }

        @Test(priority = 1)
        public void createBoard() {
            String boardName = "Beyza Board - " + System.currentTimeMillis();
            Response response = boardPage.createBoard(boardName);
            Assert.assertEquals(response.statusCode(), 200, "Board creation failed");

            boardId = response.jsonPath().getString("id");
            String createdBoardName = response.jsonPath().getString("name");
            listId = boardPage.getFirstListId(boardId);

            logger.info("Board created: {} (ID: {})", createdBoardName, boardId);
            logger.info("Default List ID: {}", listId);
        }

        @Test(priority = 2, dependsOnMethods = "createBoard")
        public void createTwoCards() {
            Response cardOneResponse = cardPage.createCard(listId, "Card 1 -   update");
            Assert.assertEquals(cardOneResponse.statusCode(), 200, "Card 1 creation failed");
            cardIds.add(cardOneResponse.path("id"));

            Response cardTwoResponse = cardPage.createCard(listId, "Card 2 - delete");
            Assert.assertEquals(cardTwoResponse.statusCode(), 200, "Card 2 creation failed");
            cardIds.add(cardTwoResponse.path("id"));

            logger.info("Created {} cards on board {}", cardIds.size(), boardId);
        }

        @Test(priority = 3, dependsOnMethods = "createTwoCards")
        public void updateRandomCard() {
            Random random = new Random();
            String cardIdToUpdate = cardIds.get(random.nextInt(cardIds.size()));
            String newCardName = "UPDATED CARD - " + System.currentTimeMillis();

            Response updateResponse = cardPage.updateCardName(cardIdToUpdate, newCardName);
            Assert.assertEquals(updateResponse.statusCode(), 200, "Card update failed");

            logger.info("Updated card {} to {}", cardIdToUpdate, newCardName);
        }

        @Test(priority = 4, dependsOnMethods = "updateRandomCard")
        public void deleteCards() {
            for (String cardId : cardIds) {
                Response response = cardPage.deleteCard(cardId);
                Assert.assertEquals(response.statusCode(), 200, "Card deletion failed for id " + cardId);
                logger.info("Deleted card {}", cardId);
            }
            cardIds.clear();
        }

        @AfterClass(alwaysRun = true)
        public void deleteBoard() {
            if (boardId != null) {
                Response response = boardPage.deleteBoard(boardId);
                Assert.assertEquals(response.statusCode(), 200, "Board deletion failed");
                logger.info("Deleted board {}", boardId);
            }
        }
    }



