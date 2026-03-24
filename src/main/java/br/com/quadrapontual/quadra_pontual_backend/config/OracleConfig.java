package br.com.quadrapontual.quadra_pontual_backend.config;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OracleConfig {

    private static final Logger logger = LoggerFactory.getLogger(OracleConfig.class);

    @Bean
    public CommandLineRunner checkDatabaseConnection(DataSource dataSource) {
        return args -> {
            logger.info("Verificando a conexão com o Oracle Cloud (Modo TLS)...");
            
            try (Connection connection = dataSource.getConnection()) {
                
                if (connection.isValid(5)) {
                    logger.info("SUCESSO! Conectado ao banco de dados: {}", connection.getMetaData().getDatabaseProductName());
                    logger.info("Usuário logado: {}", connection.getMetaData().getUserName());
                } else {
                    logger.warn("A conexão foi estabelecida, mas não respondeu ao teste de validação.");
                }
                
            } catch (SQLException e) {
                logger.error("ERRO: Não foi possível conectar ao banco de dados Oracle Cloud!", e);
                logger.error("Causa raiz: {}", e.getMessage());
            }
        };
    }
}