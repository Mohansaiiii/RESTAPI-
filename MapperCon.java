package com.abhi.LearningRestAPI.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperCon {
    @Bean
    public ModelMapper modelmapper(){
        return  new ModelMapper();
    }
}
