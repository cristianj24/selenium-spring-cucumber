import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features",
        plugin = { "me.jvt.cucumber.report.PrettyReports:target/cucumber" ,
                "pretty", "json:target/cucumber-reportse/Cucumber.json"})
        //"com.mesaj.app.util.reporting.JLReporter"})//Elascsearch y kibakana
public class CucumberTest {

}
