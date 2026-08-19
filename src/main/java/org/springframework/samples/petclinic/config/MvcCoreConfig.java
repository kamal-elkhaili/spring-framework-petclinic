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

import java.util.Set;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.format.support.FormattingConversionService;
import org.springframework.format.support.FormattingConversionServiceFactoryBean;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.samples.petclinic.web.PetTypeFormatter;
import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
import org.springframework.web.servlet.handler.SimpleMappingExceptionResolver;

/**
 * DispatcherServlet application context for PetClinic's web tier.
 * <p/>
 * Java configuration replacing {@code spring/mvc-core-config.xml}. {@link WebMvcConfigurationSupport} is extended
 * rather than using {@code @EnableWebMvc} so that the {@code conversionService} bean below is used as the MVC
 * conversion service, as the {@code conversion-service} attribute of {@code <mvc:annotation-driven/>} used to do.
 */
@Configuration(proxyBeanMethods = false)
@ComponentScan("org.springframework.samples.petclinic.web")
@Import(MvcViewConfig.class)
public class MvcCoreConfig extends WebMvcConfigurationSupport {

    /**
     * All resources inside folder src/main/webapp/resources are mapped so they can be referred to inside JSP files
     * (see htmlHeader.jsp for more details). WebJars are used so Javascript and CSS libs can be declared as Maven
     * dependencies (Bootstrap, Font Awesome...).
     */
    @Override
    protected void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/resources/**").addResourceLocations("/resources/");
        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
    }

    @Override
    protected void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("welcome");
    }

    /**
     * Serves static resources (*.html, ...) from src/main/webapp/. Required when both servlet-mapping is '/' and
     * static resources need to be served.
     */
    @Override
    protected void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
        configurer.enable();
    }

    @Bean
    public FormattingConversionServiceFactoryBean conversionService(ClinicService clinicService) {
        FormattingConversionServiceFactoryBean conversionService = new FormattingConversionServiceFactoryBean();
        conversionService.setFormatters(Set.of(new PetTypeFormatter(clinicService)));
        return conversionService;
    }

    @Override
    public FormattingConversionService mvcConversionService() {
        return getApplicationContext().getBean("conversionService", FormattingConversionService.class);
    }

    /**
     * Message source for this context, loaded from localized "messages_xx" files stored inside src/main/resources.
     */
    @Bean
    public MessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("messages/messages");
        return messageSource;
    }

    /**
     * Resolves specific types of exceptions to corresponding logical view names for error views. The view name is
     * resolved using the InternalResourceViewResolver declared in {@link MvcViewConfig}, so 'exception' results into
     * 'WEB-INF/jsp/exception.jsp'. The warn log category is needed, otherwise exceptions won't be logged anywhere.
     */
    @Bean
    public SimpleMappingExceptionResolver simpleMappingExceptionResolver() {
        SimpleMappingExceptionResolver exceptionResolver = new SimpleMappingExceptionResolver();
        exceptionResolver.setDefaultErrorView("exception");
        exceptionResolver.setWarnLogCategory("warn");
        return exceptionResolver;
    }

}
