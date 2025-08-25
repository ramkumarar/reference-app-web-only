package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;
import org.springframework.web.ErrorResponseException;

/**
 * ArchUnit tests enforcing layer dependency rules based on scaffolding guidelines.
 * Tests proper layer separation and dependency direction.
 */
class LayerDependencyRulesTest extends ArchitectureTest {

    @Test
    void webLayerShouldOnlyDependOnServiceAndDomainLayers() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(API_CONTROLLERS_PACKAGES)
                .should()
                .onlyDependOnClassesThat()
                .resideInAnyPackage(
                    API_CONTROLLERS_PACKAGES,
                    API_DTOS_PACKAGES,
                    SERVICES_PACKAGES,
                    MODULES_PACKAGES,
                    CONFIG_PACKAGES,
                    "java..",
                    "org.springframework..",
                    "jakarta..",
                    "lombok..",
                    "com.fasterxml.jackson..",
                    "org.slf4j.."
                )
                .because("Web layer should not directly access data layer or external clients");
        rule.check(classes);
    }

    @Test
    void serviceLayerShouldNotDependOnWebLayer() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .that()
                .resideInAnyPackage(SERVICES_PACKAGES)
                .should()
                .dependOnClassesThat()
                .resideInAnyPackage(API_CONTROLLERS_PACKAGES)
                .because("Service layer should not depend on web layer");
        rule.check(classes);
    }

    @Test
    void domainLayerShouldOnlyDependOnDomainAndStandardLibraries() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(MODULES_PACKAGES)
                .should()
                .onlyDependOnClassesThat(
                        // Start with the correct predicate factory
                        JavaClass.Predicates.resideInAnyPackage(
                                        MODULES_PACKAGES,
                                        "java..",
                                        "lombok..",
                                        "jakarta..",
                                        "com.fasterxml.jackson..",
                                        "org.apache.commons.lang3..",
                                        "org.springframework.security.core..",
                                        "org.springframework.data.annotation..",
                                        "org.springframework.web.client..",
                                        "org.springframework.web.bind.annotation",
                                        "org.springframework.web.service.annotation",
                                        "org.springframework.boot.web.client..",
                                        "org.springframework.context..",
                                        "org.springframework.boot.context..",
                                        "org.springframework.http..",
                                        "org.springframework.web.service.invoker..",
                                        "org.springframework.stereotype..",
                                        "com.natwest.txb.skaffoldtemplate.config..",
                                        "org.slf4j.."
                                )
                                // Chain the .or() condition for the specific class
                                .or(JavaClass.Predicates.equivalentTo(ErrorResponseException.class))
                )
                .because("Domain layer should be independent of infrastructure concerns, allowing only specific framework exceptions.");

        rule.check(classes);
    }

    @Test
    void clientsShouldOnlyBeAccessedByServicesAndConfig() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(CLIENTS_PACKAGES)
                .should()
                .onlyBeAccessed()
                .byAnyPackage(
                    SERVICES_PACKAGES,
                    CLIENTS_CONFIG_PACKAGES,
                    CLIENTS_PACKAGES,
                    MODULE_CONFIG_PACKAGES
                )
                .because("HTTP clients should only be accessed by services and configuration");
        rule.check(classes);
    }

    @Test
    void dtosShouldOnlyBeAccessedByWebLayerAndServices() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(API_DTOS_PACKAGES)
                .should()
                .onlyBeAccessed()
                .byAnyPackage(
                    API_CONTROLLERS_PACKAGES,
                    API_DTOS_PACKAGES,
                    SERVICES_PACKAGES,
                    CLIENTS_PACKAGES,
                    DATA_MAPPERS_PACKAGES,
                    CONFIG_PACKAGES
                )
                .because("DTOs should only be accessed by web layer, services, and mappers");
        rule.check(classes);
    }
}
