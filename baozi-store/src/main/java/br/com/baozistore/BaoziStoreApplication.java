package br.com.baozistore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da API REST da Baozi Store.
 * Para executar no Eclipse: botão direito > Run As > Java Application
 * (ou Run As > Spring Boot App, se o Spring Tools estiver instalado).
 *
 * Autora: Larissa Royer - RU 5274854
 */
@SpringBootApplication
public class BaoziStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BaoziStoreApplication.class, args);
    }
}
