package org.springframework.samples.petclinic.config;

import org.mockito.Mockito;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.samples.petclinic.service.ClinicService;

/**
 * Provides a mocked {@link ClinicService} to the web layer tests.
 */
@Configuration(proxyBeanMethods = false)
public class MvcTestConfig {

    @Bean
    public ClinicService clinicService() {
        return Mockito.mock(ClinicService.class);
    }

}
