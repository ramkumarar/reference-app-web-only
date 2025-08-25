package com.natwest.txb.skaffoldtemplate;

import com.natwest.txb.skaffoldtemplate.common.KarateUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static com.natwest.txb.skaffoldtemplate.common.KarateUtil.runTestAndGenerateReport;

@Slf4j
class AppApiTests {


    @Test
    void testActuatorFeature() {
        runTestAndGenerateReport("actuator");
    }


    @Test
    void testInfoFeature() {
        runTestAndGenerateReport("skaffold-info");
    }


    @AfterAll
    public static void generateReport() {
        KarateUtil.generateReport("target/karate-json-reports");
    }
}
