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

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.samples.petclinic.model.Vets;
import org.springframework.web.accept.ContentNegotiationManager;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.BeanNameViewResolver;
import org.springframework.web.servlet.view.ContentNegotiatingViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;
import org.springframework.web.servlet.view.xml.MarshallingView;

/**
 * View resolution of PetClinic's web tier.
 * <p/>
 * Java configuration replacing {@code spring/mvc-view-config.xml}.
 */
@Configuration(proxyBeanMethods = false)
class MvcViewConfig {

    /**
     * The ContentNegotiatingViewResolver delegates to the InternalResourceViewResolver and BeanNameViewResolver, and
     * uses the requested media type (determined by the path extension) to pick a matching view. When the media type is
     * 'text/html', it will delegate to the InternalResourceViewResolver's JstlView, otherwise to the
     * BeanNameViewResolver.
     */
    @Bean
    ViewResolver viewResolver(ContentNegotiationManager contentNegotiationManager,
                              BeanNameViewResolver beanNameViewResolver,
                              InternalResourceViewResolver internalResourceViewResolver) {
        View defaultView = new JstlView("");

        ContentNegotiatingViewResolver viewResolver = new ContentNegotiatingViewResolver();
        viewResolver.setContentNegotiationManager(contentNegotiationManager);
        viewResolver.setViewResolvers(new ArrayList<>(List.of(beanNameViewResolver, internalResourceViewResolver)));
        viewResolver.setDefaultViews(new ArrayList<>(List.of(defaultView)));
        viewResolver.setUseNotAcceptableStatusCode(true);
        viewResolver.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return viewResolver;
    }

    @Bean
    BeanNameViewResolver beanNameViewResolver() {
        return new BeanNameViewResolver();
    }

    @Bean
    InternalResourceViewResolver internalResourceViewResolver() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setViewClass(JstlView.class);
        viewResolver.setPrefix("/WEB-INF/jsp/");
        viewResolver.setSuffix(".jsp");
        return viewResolver;
    }

    /**
     * Renders an XML view. Used by the BeanNameViewResolver.
     */
    @Bean(name = "vets/vetList.xml")
    View vetListXmlView(Jaxb2Marshaller marshaller) {
        return new MarshallingView(marshaller);
    }

    /**
     * Object-XML mapping declared using annotations inside {@link Vets}.
     */
    @Bean
    Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setClassesToBeBound(Vets.class);
        return marshaller;
    }

}
