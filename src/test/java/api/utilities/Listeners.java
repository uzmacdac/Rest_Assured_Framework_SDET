package api.utilities;	

import java.io.IOException;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;



public class Listeners implements ITestListener {
	
	ExtentTest test;
	ExtentReports extent = ExtentReportManager.getReportObject();
	
	// thread 
	ThreadLocal<ExtentTest> extent_threadLocal = new ThreadLocal<ExtentTest>(); 
	
	@Override
    public void onTestStart(ITestResult result) {
		// test_case_name = result.getMethod().getMethodName()
		test = extent.createTest(result.getMethod().getMethodName());
		//test.assignCategory(result.getMethod().getGroups());
		//test.createNode(result.getName());
		// Assign unique thread id 
		extent_threadLocal.set(test);
		
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		// Assign unique thread id 
        test.log(Status.PASS, "Test Passed");  
    }

    @Override
    public void onTestFailure(ITestResult result) {
    		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		// Assign unique thread id 
        
    		test.log(Status.FAIL, "Test Fail");
	    	//it is not thread safe 
	    	//test.fail(result.getThrowable());
	    	
	    	// it is thread safe
	    	extent_threadLocal.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
    		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.SKIP, "Test Skip");
		// it is thread safe
		extent_threadLocal.get().fail(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

}
