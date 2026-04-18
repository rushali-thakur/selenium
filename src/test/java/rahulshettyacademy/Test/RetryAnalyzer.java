package rahulshettyacademy.Test;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    int count = 0;
    int maxCount =3;

    @Override
    public boolean retry(ITestResult result) {
        if(maxCount>count){
            count++;
            return true;
        }
        return false;
    }
}
