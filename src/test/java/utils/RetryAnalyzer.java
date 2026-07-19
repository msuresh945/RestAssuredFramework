package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retries a failed test up to MAX_RETRY times before letting it fail for
 * real. Guards against transient network blips in CI rather than masking
 * genuine bugs - a test that only ever passes on retry should still be
 * investigated, but this keeps a flaky network hiccup from failing a build.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int MAX_RETRY = 2;
    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRY) {
            retryCount++;
            return true;
        }
        return false;
    }
}
