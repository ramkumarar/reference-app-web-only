package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

/**
 * ArchUnit tests enforcing Spring Boot scaffolding guidelines and structure.
 * Tests package organization, layer separation, and Spring Boot best practices.
 */
class SpringBootScaffoldingRulesTest extends ArchitectureTest {

    @Test
    void springSingletonComponentsShouldOnlyHaveFinalFields() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .areAnnotatedWith(Service.class)
                .or()
                .areAnnotatedWith(Component.class)                
                .or()
                .areAnnotatedWith(Controller.class)
                .or()
                .areAnnotatedWith(RestController.class)
                .or()
                .areAnnotatedWith(Repository.class)
                .should()
                .haveOnlyFinalFields()
                .because("Spring singleton components should be immutable with constructor injection");
        rule.check(classes);
    }

    @Test
    void serviceClassesShouldBeAnnotatedWithServiceAnnotation() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Service")
                .and()
                .areNotInterfaces()
                .and()
                .resideInAnyPackage(SERVICES_PACKAGES)
                .should()
                .beAnnotatedWith(Service.class)
                .because("Service classes should be properly annotated");
        rule.check(classes);
    }

    @Test
    void controllerClassesShouldBeAnnotatedWithRestControllerAnnotation() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Controller")
                .and()
                .resideInAnyPackage(API_CONTROLLERS_PACKAGES)
                .should()
                .beAnnotatedWith(RestController.class)
                .because("Controller classes should use @RestController for REST APIs");
        rule.check(classes);
    }

    @Test
    void configurationClassesShouldResideInConfigPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .areAnnotatedWith("org.springframework.context.annotation.Configuration")
                .should()
                .resideInAnyPackage(CONFIG_PACKAGES, MODULE_CONFIG_PACKAGES, CLIENTS_CONFIG_PACKAGES)
                .because("Configuration classes should be in config packages");
        rule.check(classes);
    }

    @Test
    void serviceClassesShouldResideInServicesPackages() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .areAnnotatedWith(Service.class)
                .should()
                .resideInAnyPackage(SERVICES_PACKAGES)
                .because("Service classes should be in services packages");
        rule.check(classes);
    }
}
