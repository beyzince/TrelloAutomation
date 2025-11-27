package org.example.config;



    public record TrelloConfig(String baseUrl, String apiKey, String token) {
        public static TrelloConfig fromEnvOrDefaults() {
            String envBaseUrl = System.getenv().getOrDefault("TRELLO_BASE_URL", "https://api.trello.com/1");
            String envApiKey = System.getenv().getOrDefault("TRELLO_API_KEY", "");
            String envToken = System.getenv().getOrDefault("TRELLO_TOKEN", "");
            return new TrelloConfig(envBaseUrl, envApiKey, envToken);
        }
    }


