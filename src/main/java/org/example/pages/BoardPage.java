package org.example.pages;


import io.restassured.response.Response;
import org.example.config.TrelloConfig;
import org.example.model.TrelloBoard;
import org.example.model.TrelloList;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class BoardPage extends BasePage {

    public BoardPage(TrelloConfig config) {
        super(config);
    }

    public Response createBoard(String name) {
        return baseRequest()
                .queryParam("name", name)
                .queryParam("defaultLists", "true")
                .post("/boards/");
    }
    public String getFirstListId(String boardId) {
        Response response = getLists(boardId);
        TrelloList firstList = mapToFirstList(response);
        return firstList.id();
    }

    public Response getLists(String boardId) {
        return baseRequest()
                .get("/boards/{id}/lists", boardId);
    }

    public TrelloBoard mapToBoard(Response response) {
        return new TrelloBoard(response.path("id"), response.path("name"));
    }

    public TrelloList mapToFirstList(Response response) {
        List<Map<String, Object>> lists = response.jsonPath().getList("");
        if (lists == null || lists.isEmpty()) {
            throw new IllegalStateException("Board does not contain any lists yet. Wait a moment and try again.");
        }
        Map<String, Object> firstList = lists.get(0);
        return new TrelloList((String) firstList.get("id"), (String) firstList.get("name"));
    }

    public Response deleteBoard(String boardId) {
        return baseRequest()
                .delete("/boards/{id}", boardId);
    }
}

