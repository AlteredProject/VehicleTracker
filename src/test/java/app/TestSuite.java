package app;

import app.config.HibernateTestConfig;
import org.junit.platform.suite.api.AfterSuite;
import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectPackages("app")
@IncludeClassNamePatterns(".*(Test|Tests)$")
public class TestSuite {

    @AfterSuite
    static void shutdown() {
        HibernateTestConfig.getEntityManagerFactory().close();
    }
}