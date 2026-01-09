package Tests;

import Report.ReportManager;
import com.shaft.listeners.TestNGListener;
import org.testng.*;

import java.util.ArrayList;
import java.util.List;

import static Tests.BaseTest.executionStatus;
import static Tests.BaseTest.iSkipCount;

public class SkipTestListener implements ITestListener {

    private final List<String> skippedTests = new ArrayList<>();

    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String reason = result.getSkipCausedBy() != null ?
                result.getSkipCausedBy().toString() :
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown reason";

        System.out.println("❗ Skipped Test: " + testName + " | Reason: " + reason);
        iSkipCount += 1;
//        executionStatus="Skip";
        try {
            ReportManager.CreateResultFile(testName, testName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        executionStatus="Skip";
        ReportManager.TestCaseExecutiveSummary();
        System.out.println(">>>>>>>inside OnTestSkipped<<<<<");
        skippedTests.add(testName);
        System.out.println("Test Skipped: " + testName);
    }

    public void onFinish(ITestContext context) {
        System.out.println("Skipped Test Cases: " + skippedTests);
    }
}

