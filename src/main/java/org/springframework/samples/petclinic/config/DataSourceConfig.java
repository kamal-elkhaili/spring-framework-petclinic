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

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.jndi.JndiObjectFactoryBean;

/**
 * PetClinic datasource definitions.
 * <p/>
 * Java configuration replacing {@code spring/datasource-config.xml}.
 */
@Configuration(proxyBeanMethods = false)
@PropertySource("classpath:spring/data-access.properties")
public class DataSourceConfig {

    /**
     * Connection pool datasource, used unless the application runs in a JEE container exposing a JNDI datasource.
     */
    @Configuration(proxyBeanMethods = false)
    @Profile("!javaee")
    static class PooledDataSourceConfig {

        @Bean
        DataSource dataSource(@Value("${jdbc.driverClassName}") String driverClassName,
                              @Value("${jdbc.url}") String url,
                              @Value("${jdbc.username}") String username,
                              @Value("${jdbc.password}") String password) {
            org.apache.tomcat.jdbc.pool.DataSource dataSource = new org.apache.tomcat.jdbc.pool.DataSource();
            dataSource.setDriverClassName(driverClassName);
            dataSource.setUrl(url);
            dataSource.setUsername(username);
            dataSource.setPassword(password);
            return dataSource;
        }
    }

    /**
     * JNDI DataSource for JEE environments.
     */
    @Configuration(proxyBeanMethods = false)
    @Profile("javaee")
    static class JndiDataSourceConfig {

        @Bean
        JndiObjectFactoryBean dataSource() {
            JndiObjectFactoryBean jndiObjectFactoryBean = new JndiObjectFactoryBean();
            jndiObjectFactoryBean.setJndiName("java:comp/env/jdbc/petclinic");
            jndiObjectFactoryBean.setExpectedType(DataSource.class);
            return jndiObjectFactoryBean;
        }
    }

    /**
     * Database initializer. If any of the script fails, the initialization stops.
     */
    @Bean
    public DataSourceInitializer dataSourceInitializer(DataSource dataSource,
                                                       @Value("${jdbc.initLocation}") Resource initLocation,
                                                       @Value("${jdbc.dataLocation}") Resource dataLocation) {
        DataSourceInitializer dataSourceInitializer = new DataSourceInitializer();
        dataSourceInitializer.setDataSource(dataSource);
        dataSourceInitializer.setDatabasePopulator(new ResourceDatabasePopulator(initLocation, dataLocation));
        return dataSourceInitializer;
    }

}
