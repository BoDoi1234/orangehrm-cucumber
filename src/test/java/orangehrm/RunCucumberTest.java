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
                "timeline:target/cucumber-report/timeline"
)
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "orangehrm")
final class RunCucumberTest {
}
