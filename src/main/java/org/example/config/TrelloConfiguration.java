package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TrelloConfiguration {

    @Bean
    public TrelloConfig trelloConfig() {
        return TrelloConfig.fromEnvOrDefaults();
    }
}
