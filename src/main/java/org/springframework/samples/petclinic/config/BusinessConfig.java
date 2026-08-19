/*
 * Copyright 2002-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Repository and service layers configuration.
 * <p/>
 * Java configuration replacing {@code spring/business-config.xml}. The persistence layer implementation is chosen
 * through one of the following Spring profiles:
 * <ul>
 *     <li>jdbc (uses Spring's JdbcClient and NamedParameterJdbcTemplate)</li>
 *     <li>jpa</li>
 *     <li>spring-data-jpa</li>
 * </ul>
 */
@Configuration(proxyBeanMethods = false)
@ComponentScan("org.springframework.samples.petclinic.service")
@EnableTransactionManagement
@Import({DataSourceConfig.class, EntityManagerFactoryConfig.class, JpaConfig.class, JdbcConfig.class,
    SpringDataJpaConfig.class})
public class BusinessConfig {

    /**
     * Replaces {@code ${...}} placeholders with values from {@code spring/data-access.properties}, system properties
     * taking precedence over the ones declared in that file.
     */
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }

}
