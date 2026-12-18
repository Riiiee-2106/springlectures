package com.example.filters.configuration;

import com.example.filters.filters.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    public FilterRegistrationBean<DummyFilter> getDummyFilterBean(){
        FilterRegistrationBean<DummyFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DummyFilter());

        registrationBean.setOrder(1);

        registrationBean.addUrlPatterns("/api/*, /admin/*");

        return registrationBean;

    }
}
