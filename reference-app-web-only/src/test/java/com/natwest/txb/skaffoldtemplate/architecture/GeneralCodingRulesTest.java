package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import com.tngtech.archunit.library.GeneralCodingRules;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noMethods;
import static com.tngtech.archunit.library.GeneralCodingRules.*;

/**
 * General coding rules tests following Spring Boot scaffolding guidelines.
 * Tests basic coding standards and best practices.
 */
class GeneralCodingRulesTest extends ArchitectureTest {

    @Test
    void noClassesShouldAccessStandardStreams() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .should(ACCESS_STANDARD_STREAMS)
                .because("Use proper logging framework instead of System.out/err");
        rule.check(classes);
    }

    @Test
    void noClassesShouldThrowGenericExceptions() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .should(THROW_GENERIC_EXCEPTIONS)
                .because("Throw specific exceptions for better error handling");
        rule.check(classes);
    }

    @Test
    void noClassesShouldUseJavaUtilLogging() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .should(USE_JAVA_UTIL_LOGGING)
                .because("Use SLF4J/Logback for consistent logging");
        rule.check(classes);
    }

    @Test
    void noClassesShouldUseJunit4Classes() {
        noClasses()
                .should()
                .accessClassesThat()
                .resideInAnyPackage("org.junit")
                .because("Tests should use JUnit 5 instead of JUnit 4")
                .check(classes);
        
        noMethods()
                .should()
                .beAnnotatedWith("org.junit.Test")
                .orShould()
                .beAnnotatedWith("org.junit.Ignore")
                .because("Tests should use JUnit 5 annotations")
                .check(classes);
    }

    @Test
    void shouldNotUseDeprecatedApis() {
        ArchRule rule = ArchRuleDefinition.noClasses()
                .should()
                .accessClassesThat()
                .areAnnotatedWith(Deprecated.class)
                .because("Avoid using deprecated APIs");
        rule.check(classes);
    }

    @Test
    void shouldNotUseFieldInjection() {
        ArchRule rule = ArchRuleDefinition.noFields()
                .should()
                .beAnnotatedWith("org.springframework.beans.factory.annotation.Autowired")
                .because("Use constructor injection instead of field injection");
        rule.check(classes);
    }
}
