package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;

/**
 * ArchUnit tests enforcing the modular package structure defined in the scaffolding guidelines.
 * Tests the package-by-feature organization and layer separation.
 */
class PackageStructureRulesTest extends ArchitectureTest {

    @Test
    void modulesShouldFollowPackageByFeatureStructure() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAPackage(MODULES_PACKAGES)
                .should()
                .resideInAnyPackage(
                    API_CONTROLLERS_PACKAGES,
                    API_DTOS_PACKAGES,
                    CLIENTS_CONFIG_PACKAGES,
                    MODULE_CONFIG_PACKAGES,
                    CLIENTS_PACKAGES,
                    DATA_ENTITIES_PACKAGES,
                    DATA_REPOSITORIES_PACKAGES,
                    DATA_MAPPERS_PACKAGES,
                    SERVICES_PACKAGES,
                    MODULE_EXCEPTION_PACKAGES,
                    BASE_PACKAGE + ".modules.*.config..",
                    BASE_PACKAGE + ".modules.*.data.enums..",
                    BASE_PACKAGE + ".modules.*.data.model.."
                )
                .because("Modules should follow the defined package structure");
        rule.check(classes);
    }

    @Test
    void controllersShouldOnlyResideInApiControllersPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Controller")
                .should()
                .resideInAnyPackage(API_CONTROLLERS_PACKAGES)
                .because("Controllers should only be in modules.*.api.controllers packages");
        rule.check(classes);
    }

    @Test
    void dtosShouldOnlyResideInApiDtosPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Dto")
                .or()
                .haveSimpleNameEndingWith("Request")
                .or()
                .haveSimpleNameEndingWith("Response")
                .should()
                .resideInAnyPackage(API_DTOS_PACKAGES)
                .because("DTOs should only be in modules.*.api.dtos packages");
        rule.check(classes);
    }

    @Test
    void httpClientInterfacesShouldResideInClientsInterfacesPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Client")
                .and()
                .areInterfaces()
                .should()
                .resideInAnyPackage(CLIENTS_PACKAGES)
                .because("HTTP client interfaces should be in modules.*.clients.interfaces packages");
        rule.check(classes);
    }

    @Test
    void noServiceImplementationsShouldResideInClientsPackages() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .that()
                .areAnnotatedWith("org.springframework.stereotype.Service")
                .should()
                .resideInAnyPackage(CLIENTS_CONFIG_PACKAGES, CLIENTS_PACKAGES)
                .because("No service implementations should be in clients packages - only interfaces and configuration");
        rule.check(classes);
    }

    @Test
    void servicesShouldOnlyResideInServicesPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Service")
                .should()
                .resideInAnyPackage(SERVICES_PACKAGES)
                .because("Services should only be in modules.*.services packages");
        rule.check(classes);
    }

    @Test
    void jobsShouldOnlyResideInJobsPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Job")
                .or()
                .areAnnotatedWith("org.springframework.scheduling.annotation.Scheduled")
                .should()
                .resideInAnyPackage(JOBS_PACKAGES)
                .because("Background jobs should only be in jobs packages");
        rule.check(classes);
    }

    @Test
    void eventHandlersShouldOnlyResideInEventHandlersPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("EventHandler")
                .or()
                .haveSimpleNameEndingWith("Listener")
                .or()
                .areAnnotatedWith("org.springframework.kafka.annotation.KafkaListener")
                .should()
                .resideInAnyPackage(EVENT_HANDLERS_PACKAGES)
                .because("Event handlers should only be in eventhandlers packages");
        rule.check(classes);
    }
}
