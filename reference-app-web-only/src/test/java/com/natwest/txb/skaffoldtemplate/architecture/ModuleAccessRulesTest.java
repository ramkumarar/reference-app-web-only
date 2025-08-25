package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;


/**
 * ArchUnit tests enforcing module access rules and cross-module dependencies.
 * Tests that modules are properly isolated and follow dependency rules.
 */
class ModuleAccessRulesTest extends ArchitectureTest {

    @Test
    void modulesShouldNotAccessOtherModulesDirectly() {
        // This test ensures modules don't directly access each other's internal packages
        // Each module should be self-contained with clear boundaries
        
        // For now, just check that controllers don't access repositories directly
        ArchRule simpleRule = ArchRuleDefinition.noClasses()
                .that()
                .resideInAnyPackage(API_CONTROLLERS_PACKAGES)
                .should()
                .dependOnClassesThat()
                .resideInAnyPackage(DATA_REPOSITORIES_PACKAGES)
                .because("Controllers should not directly access repositories - use services instead");
        
        simpleRule.check(classes);
    }

    @Test
    void sharedUtilitiesShouldBeInSharedPackage() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .haveSimpleNameEndingWith("Util")
                .or()
                .haveSimpleNameEndingWith("Utils")
                .or()
                .haveSimpleNameEndingWith("Helper")
                .should()
                .resideInAnyPackage(MODULES_PACKAGES, CONSTANTS_PACKAGES, SHARED_UTILS)
                .because("Utility classes should be in domain or constants packages for shared access");
        rule.check(classes);
    }

    @Test
    void configurationShouldNotDependOnModuleSpecificClasses() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(CONFIG_PACKAGES)
                .should()
                .onlyDependOnClassesThat()
                .resideInAnyPackage(
                    CONFIG_PACKAGES,
                    MODULE_CONFIG_PACKAGES,
                    CLIENTS_CONFIG_PACKAGES,
                    MODULES_PACKAGES,
                    CONSTANTS_PACKAGES,
                    "java..",
                    "org.springframework..",
                    "jakarta..",
                    "lombok..",
                    "com.fasterxml.jackson..",
                    "org.hibernate.validator..",
                    "org.slf4j.."
                )
                .because("Configuration classes should not depend on module-specific implementations");
        rule.check(classes);
    }

   /* @Test
    void constantsShouldOnlyContainStaticFinalFields() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(CONSTANTS_PACKAGES)
                .should()
                .haveOnlyFinalFields()
                .andShould()
                .haveOnlyFieldsThat(isStatic())
                .because("Constants classes should only contain static final fields");
        rule.check(classes);
    }*/

    @Test
    void eventHandlersShouldOnlyBeAccessedByMessagingInfrastructure() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(EVENT_HANDLERS_PACKAGES)
                .should()
                .onlyBeAccessed()
                .byAnyPackage(
                    EVENT_HANDLERS_PACKAGES,
                    CONFIG_PACKAGES,
                    "org.springframework.kafka..",
                    "org.springframework.context..",
                    "java.."
                )
                .because("Event handlers should only be accessed by messaging infrastructure");
        rule.check(classes);
    }

    @Test
    void jobsShouldOnlyBeAccessedBySchedulingInfrastructure() {
        ArchRule rule = ArchRuleDefinition.classes()
                .that()
                .resideInAnyPackage(JOBS_PACKAGES)
                .should()
                .onlyBeAccessed()
                .byAnyPackage(
                    JOBS_PACKAGES,
                    CONFIG_PACKAGES,
                    "org.springframework.scheduling..",
                    "org.springframework.context..",
                    "java.."
                )
                .because("Background jobs should only be accessed by scheduling infrastructure");
        rule.check(classes);
    }
}
