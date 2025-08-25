package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;

/**
 * ArchUnit tests enforcing specific scaffolding standards and best practices.
 * Tests Java records for DTOs, HTTP client patterns, and other scaffolding requirements.
 */
class ScaffoldingStandardsTest extends ArchitectureTest {

    @Test
    void dtosShouldBeJavaRecords() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(API_DTOS_PACKAGES)
                .and()
                .haveSimpleNameEndingWith("Dto")
                .or()
                .haveSimpleNameEndingWith("Request")
                .or()
                .haveSimpleNameEndingWith("Response")
                .should()
                .beRecords()
                .because("DTOs should be Java records according to scaffolding guidelines");
        rule.check(classes);
    }

    @Test
    void dtosShouldNotUseDataAnnotation() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .that()
                .resideInAnyPackage(API_DTOS_PACKAGES)
                .should()
                .beAnnotatedWith("lombok.Data")
                .because("DTOs should be Java records, not POJOs with @Data annotation");
        rule.check(classes);
    }

    @Test
    void httpClientInterfacesShouldUseHttpExchangeAnnotation() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(CLIENTS_PACKAGES)
                .and()
                .areInterfaces()
                .and()
                .haveSimpleNameEndingWith("Client")
                .should()
                .beAnnotatedWith("org.springframework.web.service.annotation.HttpExchange")
                .because("HTTP client interfaces should use @HttpExchange for declarative clients");
        rule.check(classes);
    }

    @Test
    void noRestTemplateUsage() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .should()
                .dependOnClassesThat()
                .haveFullyQualifiedName("org.springframework.web.client.RestTemplate")
                .because("Use RestClient instead of RestTemplate according to scaffolding guidelines");
        rule.check(classes);
    }
    @Test
    void httpClientConfigClassesShouldOnlyHaveApprovedDependencies() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(CLIENTS_CONFIG_PACKAGES)
                .and()
                .haveSimpleNameEndingWith("Config")
                .should().onlyDependOnClassesThat()
                .resideInAnyPackage(
                        MODULES_PACKAGES, // Project's own classes
                        CONFIG_PACKAGES,
                        "java..",
                        "org.slf4j..",
                        "org.springframework.context.annotation..",
                        "org.springframework.http..",
                        "org.springframework.web.service.invoker..",
                        "org.springframework.boot.web.client..",
                        "org.springframework.boot.context.properties..",
                        "org.springframework.web.client.."
                )
                .because("HTTP client configurations should only depend on an approved set of packages to ensure a clean architecture. " +
                        "This includes the declarative RestClient and its supporting libraries.");
        rule.check(classes);
    }

    @Test
    void testClassesShouldNotUseJUnit4() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .should()
                .dependOnClassesThat()
                .resideInAnyPackage("org.junit")
                .because("Tests should use JUnit 5 instead of JUnit 4");
        rule.check(classes);
    }

    @Test
    void shouldUseMockitoBeanInsteadOfMockBean() {
        ArchRule rule = ArchRuleDefinition.noFields()
                .should()
                .beAnnotatedWith("org.springframework.boot.test.mock.mockito.MockBean")
                .because("Use @MockitoBean instead of deprecated @MockBean for Spring Boot 3.4.0+ compatibility");
        rule.check(classes);
    }
}
