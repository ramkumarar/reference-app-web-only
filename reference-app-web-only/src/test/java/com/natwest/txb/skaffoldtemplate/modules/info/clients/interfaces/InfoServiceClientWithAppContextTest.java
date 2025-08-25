package com.natwest.txb.skaffoldtemplate.modules.info.clients.interfaces;

import com.github.tomakehurst.wiremock.client.WireMock;
import com.natwest.txb.skaffoldtemplate.base.config.ContainersConfig;
import com.natwest.txb.skaffoldtemplate.modules.info.api.dtos.InfoResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.wiremock.integrations.testcontainers.WireMockContainer;

@SpringBootTest
@Import({ContainersConfig.class})
public class InfoServiceClientWithAppContextTest {

    @Autowired
    WireMockContainer wireMockContainer;

    @Autowired
    InfoServiceClient infoServiceClient;

    private WireMock wireMock;

    @BeforeEach
    void setUp() {
        // Create WireMock client instance
        wireMock = new WireMock(
                wireMockContainer.getHost(),
                wireMockContainer.getMappedPort(8080)
        );

        // Clear any existing mappings
        wireMock.resetMappings();
    }

    @Test
    void testWithMock() {
        // given
        wireMock.register(
                WireMock.get(WireMock.urlEqualTo("/info"))
                        .willReturn(WireMock.aResponse()
                                .withStatus(200)
                                .withHeader("Content-Type", "application/json")
                                .withBody("{\"serviceName\": \"external-info-service\",\"version\": \"1.0.0\",\"description\": \"Mocked external service\", \"template\": \"web-only\"}"))
        );

        // when
        InfoResponseDto infoResponseDto = infoServiceClient.getInfo();

        // then
        wireMock.verifyThat(WireMock.getRequestedFor(WireMock.urlEqualTo("/info")));
    }
}
