package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

    private static final int MAX_RETRY = 2;
    private int attempt = 0;

    @Override
    public boolean retry(ITestResult iTestResult) {
        if (!iTestResult.isSuccess() && attempt < MAX_RETRY) {
            attempt++;
            System.out.printf("Retrying test %s (%d/%d)%n",
                    iTestResult.getName(), attempt, MAX_RETRY);
            return true; // TestNG перезапустит тест
        }
        return false; // больше не ретраим
    }
}