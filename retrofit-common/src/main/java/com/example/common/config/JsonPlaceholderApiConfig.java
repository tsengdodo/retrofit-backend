package com.example.common.config;

import com.example.common.mware.JsonPlaceholderApiService;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.concurrent.TimeUnit;

@Configuration
public class JsonPlaceholderApiConfig {
    @Value("${external-connect.timeout.connect}")
    private long connectTimeout;

    @Value("${external-connect.timeout.read}")
    private long readTimeout;

    @Value("${external-connect.timeout.write}")
    private long writeTimeout;

    @Bean
    public JsonPlaceholderApiService jsonPlaceholderApiService(ObjectMapper objectMapper) {
        OkHttpClient.Builder httpClient = new OkHttpClient.Builder()
                .connectTimeout(connectTimeout, TimeUnit.SECONDS)
                .readTimeout(readTimeout, TimeUnit.SECONDS)
                .writeTimeout(writeTimeout, TimeUnit.SECONDS);

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor(); // HttpLoggingInterceptor需要加dependency
        logging.setLevel(HttpLoggingInterceptor.Level.BASIC); // 決定呼叫外部api時，留下的日誌詳細程度
        httpClient.addInterceptor(logging);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://xxx")
                .client(httpClient.build())
                .addConverterFactory(JacksonConverterFactory.create(objectMapper)) // JacksonConverterFactory需要加dependency
                .build();
        return  retrofit.create(JsonPlaceholderApiService.class);
    }
}
