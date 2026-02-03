package com.task.cdq;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.base.DescribedPredicate.not;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAPackage;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.task.cdq", importOptions = {ImportOption.DoNotIncludeTests.class})
public class ArchitectureTest {

    @ArchTest
    static final ArchRule api_should_not_import_domain =
            noClasses().that().resideInAPackage("..api..")
                    .should().dependOnClassesThat().resideInAPackage("..domain..");

    @ArchTest
    static final ArchRule api_should_not_import_infrastructure =
            noClasses().that().resideInAPackage("..api..")
                    .should().dependOnClassesThat().resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule api_should_not_import_integration =
            noClasses().that().resideInAPackage("..api..")
                    .should().dependOnClassesThat().resideInAPackage("..integration..");

    @ArchTest
    static final ArchRule application_should_not_import_infrastructure =
            noClasses().that().resideInAPackage("..application..")
                    .should().dependOnClassesThat().resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule domain_should_not_import_spring =
            noClasses().that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat(
                            resideInAPackage("org.springframework..")
                                    .and(not(resideInAPackage("org.springframework.data.annotation..")))
                                    .and(not(resideInAPackage("org.springframework.data.mongodb.core.mapping..")))
                    );
}
