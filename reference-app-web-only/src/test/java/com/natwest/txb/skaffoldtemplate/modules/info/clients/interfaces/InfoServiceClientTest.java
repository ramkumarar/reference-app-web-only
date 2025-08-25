package com.natwest.txb.skaffoldtemplate.modules.info.clients.interfaces;

import com.natwest.txb.skaffoldtemplate.modules.info.api.dtos.InfoResponseDto;
import com.natwest.txb.skaffoldtemplate.modules.info.clients.config.RestClientConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.client.match.MockRestRequestMatchers;
import org.springframework.test.web.client.response.MockRestResponseCreators;
import org.springframework.web.client.HttpServerErrorException.ServiceUnavailable;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@RestClientTest({InfoServiceClient.class, RestClientConfig.class})
@TestPropertySource(properties = {
        "app.services.info-service-base-url=http://localhost:8080"
})
class InfoServiceClientTest {

    @Autowired
    private InfoServiceClient infoServiceClient;

    @Autowired
    private MockRestServiceServer mockRestServiceServer;

    @Value("${app.services.info-service-base-url}")
    private String baseUrl;

    @Test
    void shouldReturnInfoFromRemoteSystem() {
        // given
        String expectedResponse = """
            {
                "serviceName": "external-info-service",
                "version": "1.0.0",
                "description": "Mocked external service",
                "template": "web-only"
            }
            """;

        this.mockRestServiceServer
                .expect(MockRestRequestMatchers.requestTo(baseUrl + "/info"))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.GET))
                .andRespond(MockRestResponseCreators
                        .withSuccess(expectedResponse, MediaType.APPLICATION_JSON));

        // when
        InfoResponseDto infoResponseDto = infoServiceClient.getInfo();
        
        // then
        assertThat(infoResponseDto.serviceName()).isEqualTo("external-info-service");
        assertThat(infoResponseDto.version()).isEqualTo("1.0.0");
        assertThat(infoResponseDto.description()).isEqualTo("Mocked external service");
        mockRestServiceServer.verify();
    }

    @Test
    void shouldHandleServiceUnavailable() {
        // given
        this.mockRestServiceServer
                .expect(MockRestRequestMatchers.requestTo(baseUrl + "/info"))
                .andRespond(MockRestResponseCreators
                        .withStatus(HttpStatus.SERVICE_UNAVAILABLE));

        // when & then
        assertThatThrownBy(() -> infoServiceClient.getInfo())
                .isInstanceOf(ServiceUnavailable.class);
    }
}