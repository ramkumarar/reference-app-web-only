package com.natwest.txb.skaffoldtemplate.modules.info.clients.config;

import com.natwest.txb.skaffoldtemplate.config.ApplicationProperties;
import com.natwest.txb.skaffoldtemplate.modules.info.clients.interfaces.InfoServiceClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.net.http.HttpClient;
import java.time.Duration;

@Slf4j
@Configuration
@EnableConfigurationProperties(ApplicationProperties.class)
public class RestClientConfig {

    @Bean
    public RestClientCustomizer restClientCustomizer(ApplicationProperties properties) {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(Duration.ofSeconds(5));

        return restClientBuilder -> {
            restClientBuilder
                    .requestFactory(requestFactory)
                    .baseUrl(properties.getServices().getInfoServiceBaseUrl())
                    .requestInterceptor((request, body, execution) -> {
                        log.debug("HTTP Request: {} {}", request.getMethod(), request.getURI());
                        return execution.execute(request, body);
                    });
        };
    }

    @Bean
    public InfoServiceClient infoServiceClient(RestClient.Builder builder) {
        RestClient restClient = builder.build();

        return HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build()
                .createClient(InfoServiceClient.class);
    }
}
