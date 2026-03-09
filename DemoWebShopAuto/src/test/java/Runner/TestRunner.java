package Runner;

//import org.junit.runner.RunWith;


//import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//import io.cucumber.junit.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/resources/features/01_home.feature",glue="Stepdefinitions",plugin= {"pretty","html:target/cucumber-report.html"})
//public class TestRunner{
public class TestRunner extends AbstractTestNGCucumberTests {

}
