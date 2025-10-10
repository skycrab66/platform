package com.fbi.platform.biz.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.text.SimpleDateFormat;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Configuration
public class ObjectMapperConfig {

    @Bean("camel")
    @Primary
    public ObjectMapper createCamelObjectMapper() {
        ObjectMapper objectMapper = createObjectMapper();
        return objectMapper;
    }

    @Bean("snake")
    public ObjectMapper createSnaekeObjectMapper() {
        ObjectMapper objectMapper = createObjectMapper();
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategy.SNAKE_CASE);
        return objectMapper;
    }

    private ObjectMapper createObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        //忽略无法识别字段
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        return objectMapper;
    }
}
