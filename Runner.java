package Run;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Ranjith\\Images\\Ranjith_S\\Cucumber3\\src\\test\\resources\\Feature\\Checking.feature",
glue="Step", dryRun=false, plugin= {"pretty","junit:target/report1/junitreport.xml"})
public class Runner {
	

}
