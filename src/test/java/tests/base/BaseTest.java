package tests.base;

import config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.RetryTransformer;

/**
 * Common ancestor for every test class.
 * <p>
 * Deliberately thin: no static RestAssured mutation happens here (that used
 * to live in BaseTest and was a thread-safety risk under parallel
 * execution - see clients.BaseService / specs.RequestSpecs instead).
 */
@Listeners(RetryTransformer.class)
public class BaseTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @BeforeSuite(alwaysRun = true)
    public void globalSetup() {
        log.info("Running suite against environment: {}", ConfigManager.currentEnv());
        log.info("Base URL: {}", ConfigManager.getBaseUrl());
    }
}
