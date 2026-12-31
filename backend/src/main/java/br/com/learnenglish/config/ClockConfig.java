package br.com.learnenglish.config;

import java.time.Clock;
import java.time.ZoneId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClockConfig {

    /** O "dia" da sequência e da meta segue este fuso, não o do servidor. */
    @Bean
    Clock clock(@Value("${app.time-zone:America/Sao_Paulo}") String zone) {

        return Clock.system(ZoneId.of(zone));
    }
}
