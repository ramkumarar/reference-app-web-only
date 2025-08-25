package com.natwest.txb.skaffoldtemplate.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.BeforeAll;

/**
 * Base class for ArchUnit tests following Spring Boot scaffolding guidelines.
 * Centralizes package name configuration for easy modification.
 */
abstract class ArchitectureTest {
    
    // Centralized package configuration - modify this constant to change base package
    static final String BASE_PACKAGE = "com.natwest.txb.skaffoldtemplate";
    
    // Core package patterns based on scaffolding structure
    static final String CONFIG_PACKAGES = BASE_PACKAGE + ".config..";
    static final String CONSTANTS_PACKAGES = BASE_PACKAGE + ".constants..";
    static final String MODULES_PACKAGES = BASE_PACKAGE + ".modules..";
    static final String JOBS_PACKAGES = BASE_PACKAGE + ".modules.*.jobs..";
    static final String EVENT_HANDLERS_PACKAGES = BASE_PACKAGE + ".modules.*.eventhandlers..";
    
    // Module-specific package patterns
    static final String API_CONTROLLERS_PACKAGES = BASE_PACKAGE + ".modules.*.api.controllers..";
    static final String API_DTOS_PACKAGES = BASE_PACKAGE + ".modules.*.api.dtos..";
    static final String MODULE_CONFIG_PACKAGES = BASE_PACKAGE + ".modules.*.config..";
    static final String CLIENTS_CONFIG_PACKAGES = BASE_PACKAGE + ".modules.*.clients.config..";
    static final String CLIENTS_PACKAGES = BASE_PACKAGE + ".modules.*.clients.interfaces..";
    static final String DATA_ENTITIES_PACKAGES = BASE_PACKAGE + ".modules.*.data.entities..";
    static final String DATA_REPOSITORIES_PACKAGES = BASE_PACKAGE + ".modules.*.data.repositories..";
    static final String DATA_MAPPERS_PACKAGES = BASE_PACKAGE + ".modules.*.data.mappers..";
    static final String SERVICES_PACKAGES = BASE_PACKAGE + ".modules.*.services..";
    static final String MODULE_EXCEPTION_PACKAGES = BASE_PACKAGE + ".modules.*.core.exceptions..";

    static final String SHARED_MODELS = BASE_PACKAGE + ".shared.*.models..";
    static final String SHARED_EXCEPTIONS = BASE_PACKAGE + ".shared.*.exceptions..";
    static final String SHARED_UTILS = BASE_PACKAGE + ".shared.*.utils..";


    
    // Web layer patterns
    static final String WEB_LAYER_PACKAGES = API_CONTROLLERS_PACKAGES;
    static final String DTO_PACKAGES = API_DTOS_PACKAGES;
    
    // Domain layer patterns  
    static final String DOMAIN_LAYER_PACKAGES = MODULES_PACKAGES + "," + 
                                               DATA_ENTITIES_PACKAGES + "," + 
                                               DATA_REPOSITORIES_PACKAGES + "," + 
                                               SERVICES_PACKAGES;
    
    // Infrastructure patterns    
    
    static JavaClasses classes;

    @BeforeAll
    public static void setUp() {
        classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_ARCHIVES)
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_JARS)
                .importPackages(BASE_PACKAGE);
    }
}
