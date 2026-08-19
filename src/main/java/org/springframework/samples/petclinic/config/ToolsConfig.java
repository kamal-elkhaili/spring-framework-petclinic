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

import java.util.Arrays;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.EnableMBeanExport;
import org.springframework.samples.petclinic.util.CallMonitoringAspect;

/**
 * Monitoring, JMX and caching infrastructure.
 * <p/>
 * Java configuration replacing {@code spring/tools-config.xml}. {@code @EnableMBeanExport} exposes the
 * {@link CallMonitoringAspect} via JMX, based on its {@code @ManagedResource}, {@code @ManagedAttribute} and
 * {@code @ManagedOperation} annotations.
 */
@Configuration(proxyBeanMethods = false)
@EnableAspectJAutoProxy
@EnableMBeanExport
@EnableCaching
public class ToolsConfig {

    /**
     * Call monitoring aspect that monitors call count and call invocation time.
     */
    @Bean
    public CallMonitoringAspect callMonitor() {
        return new CallMonitoringAspect();
    }

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCacheNames(Arrays.asList("default", "vets"));
        return cacheManager;
    }

}
