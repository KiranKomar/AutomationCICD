package KiranTest.TestComponent;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.util.RetryAnalyzerCount;

public class Retry implements IRetryAnalyzer{
	int count=0;
	int maxtry=1;
	@Override
	public boolean retry(ITestResult result) {
		
		if(count<maxtry)
		{
			count++;
			return true;
			
		}
		return false;
	}

}
