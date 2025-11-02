package utils;

import lombok.extern.log4j.Log4j2;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

@Log4j2
public class Retry implements IRetryAnalyzer {

    private static final int MAX_RETRY = 2;
    private int attempt = 0;

    @Override
    public boolean retry(ITestResult iTestResult) {
        if (!iTestResult.isSuccess() && attempt < MAX_RETRY) {
            attempt++;
            System.out.printf("Retrying test %s (%d/%d)%n",
                    iTestResult.getName(), attempt, MAX_RETRY);
            log.warn("Retrying once again");
            return true; // TestNG перезапустит тест
        }
        return false; // больше не ретраим
    }
}