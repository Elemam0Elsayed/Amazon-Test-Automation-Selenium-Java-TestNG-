
package Listeners;

import drivers.WebDriverFactory;
import org.testng.*;
import util.ReadProrerties;
import util.allureUtils;
import util.screenShotUtils;

public class TestNGListeners implements IInvokedMethodListener,
        ITestListener, IExecutionListener {

    // Before each test method execution
    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            System.out.println(method.getTestMethod().getMethodName() + " started");
        }
    }

    // After each test method execution
    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            screenShotUtils.takeScreenShot(WebDriverFactory.getInstance(), testResult.getName());
            System.out.println(method.getTestMethod().getMethodName() + " finished");
        }
    }

    // When a test passes
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " passed");
    }

    // When a test fails
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " failed");
    }

    // When a test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " skipped");
    }

    // When execution starts
    @Override
    public void onExecutionStart() {
        System.out.println("Test Execution Started");
        ReadProrerties.LoadProperties();
        allureUtils.cleanAllureReport();
    }

    // When execution finishes
    @Override
    public void onExecutionFinish() {
        System.out.println("Test Execution Finished");
        allureUtils.setAllureEnvironment();
    }
}
