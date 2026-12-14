package orangehrm;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("orangehrm")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, " +
                "json:target/cucumber-report/cucumber.json, " +
                "html:target/cucumber-report/cucumber.html, " +
                "rerun:target/rerun.txt, " +
                "io.qameta.allure.cucumber8jvm.AllureCucumber8Jvm, " +
                "timeline:target/allure-report/timeline"
)
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "orangehrm")
@ConfigurationParameter(key = "cucumber.execution.parallel.enabled", value = "true")
@ConfigurationParameter(key = "cucumber.execution.parallel.config.strategy", value = "fixed")
@ConfigurationParameter(key = "cucumber.execution.parallel.config.fixed.parallelism", value = "3")
@ConfigurationParameter(key = "cucumber.execution.parallel.config.fixed.max-pool-size", value = "5")
//@ConfigurationParameter(key = "cucumber.execution.execution-mode.feature", value = "same_thread")
final class RunCucumberTest {
}
