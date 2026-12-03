package com.permyakov.db_lab.config;

import com.permyakov.db_lab.service.SpaceResearchService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoDataInitializer implements ApplicationRunner {

    private final SpaceResearchService service;

    public DemoDataInitializer(SpaceResearchService service) {
        this.service = service;
    }

    @Override
    public void run(ApplicationArguments args) {
        service.createDemoData();
    }
}
