package tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
	LoginTest.class,
	ChatbotFlowTest.class,
	APIResponseTest.class
})

public class RegressionSuite {

}
