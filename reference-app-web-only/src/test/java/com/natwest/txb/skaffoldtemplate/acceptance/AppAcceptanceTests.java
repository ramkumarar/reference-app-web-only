package com.natwest.txb.skaffoldtemplate.acceptance;

import com.natwest.txb.skaffoldtemplate.Application;
import com.natwest.txb.skaffoldtemplate.common.KarateUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static com.natwest.txb.skaffoldtemplate.common.KarateUtil.runTestAndGenerateReport;

@SpringBootTest(
        classes = Application.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Slf4j
class AppAcceptanceTests {

    @LocalServerPort
    private Integer localServerPort;


    @Test
    void testActuatorFeature() {
        runTestAndGenerateReport("actuator", localServerPort);
    }


    @Test
    void testInfoFeature() {
        runTestAndGenerateReport("skaffold-info", localServerPort);
    }


    @AfterAll
    public static void generateReport() {
        KarateUtil.generateReport("target/karate-json-reports");
    }
}
