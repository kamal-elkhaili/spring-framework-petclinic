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

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Loads JPA repositories.
 * <p/>
 * They automatically are transactional due to {@code @Transactional}, their EntityManager is auto-injected due to
 * {@code @PersistenceContext} and their PersistenceExceptions are auto-translated due to {@code @Repository}.
 * <p/>
 * Java configuration replacing the {@code jpa} section of {@code spring/business-config.xml}.
 */
@Configuration(proxyBeanMethods = false)
@Profile("jpa")
@ComponentScan("org.springframework.samples.petclinic.repository.jpa")
class JpaConfig {

}
