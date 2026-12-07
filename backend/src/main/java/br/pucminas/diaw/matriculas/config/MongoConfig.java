package br.pucminas.diaw.matriculas.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuracao explicita do cliente MongoDB.
 *
 * Le a URI de conexao diretamente da variavel de ambiente MONGODB_URI (ou da
 * propriedade de sistema MONGODB_URI). Esse bean sobrepoe a auto-configuracao
 * do Spring Boot, garantindo que a URI do MongoDB Atlas seja efetivamente
 * aplicada (incluindo SSL e resolucao SRV do +srv).
 */
@Configuration
public class MongoConfig {

    @Bean
    public MongoClient mongoClient() {
        String uri = System.getenv("MONGODB_URI");
        if (uri == null || uri.isBlank()) {
            uri = System.getProperty("MONGODB_URI");
        }
        if (uri == null || uri.isBlank()) {
            // Fallback para desenvolvimento local.
            uri = "mongodb://localhost:27017/matriculas";
        }

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(uri))
                .build();
        return MongoClients.create(settings);
    }
}
