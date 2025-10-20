package com.projeto.atendimento_api.config;

import com.projeto.atendimento_api.model.Cid10;
import com.projeto.atendimento_api.repository.Cid10Repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(Cid10Repository cid10Repository) {
        return args -> {
            List<Cid10> cids = Arrays.asList(
                    new Cid10("J09", "Gripe devido ao vírus influenza zoonótico"),
                    new Cid10("J10", "Gripe devido ao vírus da gripe sazonal identificado"),
                    new Cid10("J11", "Influenza, vírus não identificado"),
                    new Cid10("J12", "Pneumonia viral, não classificada em outra parte"),
                    new Cid10("J13", "Pneumonia por Streptococcus pneumoniae"),
                    new Cid10("J14", "Pneumonia por Haemophilus influenzae"),
                    new Cid10("J15", "Pneumonia bacteriana, não classificada em outra parte"),
                    new Cid10("J16", "Pneumonia por outros organismos infecciosos, não classificados em outra parte"),
                    new Cid10("J17", "Pneumonia em doenças classificadas em outra parte"),
                    new Cid10("J18", "Pneumonia, organismo não especificado"));

            for (Cid10 cid : cids) {
                if (cid10Repository.findByCodigo(cid.getCodigo()).isEmpty()) {
                    cid10Repository.save(cid);
                }
            }

            System.out.println("✅ CIDs iniciais carregados!");
        };
    }
}
