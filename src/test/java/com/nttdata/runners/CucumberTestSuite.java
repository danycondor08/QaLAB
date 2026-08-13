package com.nttdata.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.nttdata.stepsdefinitions"},
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        tags = "@login" // <-- Esto le indica a Cucumber que solo ejecute los escenarios con esta etiqueta
)
public class CucumberTestSuite {
}