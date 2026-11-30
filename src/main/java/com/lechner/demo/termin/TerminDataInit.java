package com.lechner.demo.termin;

import java.time.LocalDate;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The Class TerminDataInit.
 */
@Slf4j
@Configuration
class TerminDataInit {

  @Bean
  CommandLineRunner initDatabase(TerminRepository repository) {

    return args -> {
      log.info("Preloading " + repository.save(new Termin("1", "introduction", LocalDate.now())));
      log.info("Preloading " + repository.save(new Termin("2", "cont", LocalDate.now())));
    };
  }
}