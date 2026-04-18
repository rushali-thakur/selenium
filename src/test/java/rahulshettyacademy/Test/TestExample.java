package rahulshettyacademy.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestExample {
    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void testMethod(){
        System.out.println("test executing.....");
        Assert.assertEquals(1,2);
    }
}
