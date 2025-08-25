package com.natwest.txb.skaffoldtemplate.common;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KarateUtil {
    public static void generateReport(String karateOutputPath) {
        Collection<File> jsonFiles = FileUtils.listFiles(new File(karateOutputPath), new String[] {"json"}, true);
        List<String> jsonPaths = new ArrayList<>(jsonFiles.size());
        jsonFiles.forEach(file -> jsonPaths.add(file.getAbsolutePath()));
        Configuration config = new Configuration(new File("target"), "demo");
        ReportBuilder reportBuilder = new ReportBuilder(jsonPaths, config);
        reportBuilder.generateReports();
    }

    public static void moveKarateJsonFiles(String source_folder, String destination_folder) { // Complexity is 4 Everything is cool!
        File sourceDirectory = new File(source_folder);
        File destinationDirectory = new File(destination_folder);

        try {
            FileUtils.copyDirectory(sourceDirectory, destinationDirectory, file -> file.getName()
                    .toLowerCase()
                    .endsWith(".json"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void runTestAndGenerateReport(String featureFileRelativePath, Integer localServerPort, String... tags) {
        String runnerPath = String.format("classpath:karate/%s", featureFileRelativePath);
        Results results = Runner.path(runnerPath)
                .systemProperty("karate.port", localServerPort.toString())
                .tags(tags)
                .outputCucumberJson(true)
                .parallel( 1);
        moveKarateJsonFiles(results.getReportDir(), "target/karate-json-reports");
        assertEquals ( 0, results.getFailCount(), results.getErrorMessages());
    }
}
