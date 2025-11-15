package listeners;

//import com.awesomeqa.utils.FilesUtils;

import utils.FilesUtils;
import utils.AllureUtils;
import utils.LogsUtils;
import org.testng.*;

import java.io.File;


public class TestNGListeners implements ITestListener, IExecutionListener, IInvokedMethodListener {
    File allure_results = new File("test-outputs/allure-results");
    File LOGS_PATH = new File("test-outputs/Logs");

    @Override
    public void onExecutionStart() {
        LogsUtils.info(" Test Execution Start :");
        FilesUtils.cleanFiles(allure_results);
        FilesUtils.cleanFiles(LOGS_PATH);
    }

    @Override
    public void onExecutionFinish() {
        LogsUtils.info("Test Execution Finished");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LogsUtils.info("Test passed Successfully :", result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogsUtils.info("Test Skipped :", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogsUtils.info("Test Failed :", result.getName());
    }


    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
            AllureUtils.attachLogsToAllure();

        }
    }


