package ma.lahjaily.springxml.config;

import ma.lahjaily.springxml.dao.CalculV1;
import ma.lahjaily.springxml.dao.CalculV2;
import ma.lahjaily.springxml.dao.ICalcul;
import ma.lahjaily.springxml.metier.Gestion;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class AppConfig {

    @Bean("cal1Java")
    public ICalcul calculV1Java() {
        return new CalculV1();
    }

    @Bean("cal2Java")
    public ICalcul calculV2Java() {
        return new CalculV2();
    }

    @Bean
    @Lazy
    public Gestion gestionJava(@Qualifier("cal1Java") ICalcul calculV1Java) {
        Gestion gestion = new Gestion();
        gestion.setCal(calculV1Java);
        return gestion;
    }
}


