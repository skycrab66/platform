package com.fbi.platform.biz.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fbi.platform.biz.facade.call.BigDataCall;
import com.fbi.platform.common.consts.CommonConst;
import com.fbi.platform.common.utils.MdcUtil;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import retrofit2.Retrofit;
import retrofit2.adapter.java8.Java8CallAdapterFactory;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.io.IOException;

/**
 * Created by yihaibo on 2025/9/08.
 */
//@Configuration
public class CallerConfig {
    @Autowired
    private TagSourceConfig sourceConfig;

    @Autowired
    @Qualifier("camel")
    private ObjectMapper objectMapper;

    @Autowired
    @Qualifier("snake")
    private ObjectMapper snakeObjectMapper;

    /**
     * todo 自动注解
     */
    @Bean
    public BigDataCall createBigDataService() {
        return createCall(BigDataCall.class, objectMapper, sourceConfig.getBigDataUrl());
    }

    private <T> T createCall(Class<T> clazz, OkHttpClient.Builder builder, ObjectMapper objectMapper, String baseUrl) {
        OkHttpClient client = buildHttpClient(builder);
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(JacksonConverterFactory.create(objectMapper))
                .addCallAdapterFactory(Java8CallAdapterFactory.create())
                .client(client)
                .build();
        return retrofit.create(clazz);
    }

    private <T> T createCall(Class<T> clazz, ObjectMapper objectMapper, String baseUrl) {
        return createCall(clazz, null, objectMapper, baseUrl);
    }


    private OkHttpClient buildHttpClient(OkHttpClient.Builder builder){
        if (builder == null){
            builder = new OkHttpClient.Builder();
        }
        setHttpClientHeader(builder);
        return builder.build();
    }

    private OkHttpClient.Builder setHttpClientHeader(OkHttpClient.Builder builder){
        return builder.addInterceptor(new Interceptor() {
            @Override
            public Response intercept(Chain chain) throws IOException {
                Request request = chain.request();
                Request diRequest = request.newBuilder()
                        .header(CommonConst.DI_HEADER_TRACEID, getTranceId())
                        .header(CommonConst.DI_HEADER_SPANID, getSpanId())
                        .build();
                return chain.proceed(diRequest);
            }
        });
    }



    private String getTranceId(){
        String traceId = MdcUtil.getTraceId();
        if (StringUtils.isEmpty(traceId)){
            traceId = MdcUtil.generateRandomId();
        }
        return traceId;
    }

    private String getSpanId(){
        String spanId = MdcUtil.getSpanId();
        if (StringUtils.isEmpty(spanId)){
            spanId = MdcUtil.generateRandomId();
        }
        return spanId;
    }



}
