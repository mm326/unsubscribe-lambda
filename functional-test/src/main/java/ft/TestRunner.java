package ft;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "classpath:features")
public class TestRunner {

    public static void main(String[] args) throws Throwable {
        String[] newArgs = new String[]{
                "--tags", "not @wip",
                "--tags", "not @local-only",
                "--tags", "not @test-tag",
                "--plugin", "pretty",
                "--plugin", "json:reports/cucumber-report.json",
                "--glue", "functional.test",
                "classpath:features"
        };

        io.cucumber.core.cli.Main.main(newArgs);
    }
}