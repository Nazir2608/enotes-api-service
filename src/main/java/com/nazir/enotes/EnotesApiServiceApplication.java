package com.nazir.enotes;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAware")
@EnableScheduling
@EnableCaching
public class EnotesApiServiceApplication implements ApplicationListener<ApplicationReadyEvent> {

    private static final Logger logger = LoggerFactory.getLogger(EnotesApiServiceApplication.class);

//    @Value("${server.port}")
//    private String port;

    @Value("${app.version}")
    private String version;

    @Value("${app.build}")
    private String build;

    public static void main(String[] args) {
        SpringApplication.run(EnotesApiServiceApplication.class, args);
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        logger.info("Application started successfully!");
        //logger.info("Port: {}", port);
        logger.info("Version: {}", version);
        logger.info("Build: {}", build);
    }
}
