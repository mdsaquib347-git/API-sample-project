package com.apiyouautomation.api.listeners;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListeners implements ITestListener {
    
    private static final Logger logger = LogManager.getLogger(TestListeners.class);

    public void onStart(ITestResult result) {

        logger.info("Test suit started ---- ");

    }

    public void onTestStart(ITestResult result) {
        logger.info("Test started " + result.getMethod().getMethodName());
      }
    

    public void onTestSuccess(ITestResult result) {
    logger.info("passed  method name " + result.getMethod().getMethodName());
    logger.info("Description  -> " + result.getMethod().getDescription());
  }

  public  void onTestFailure(ITestResult result) {
    logger.info("Failed  method name " + result.getMethod().getMethodName());
    logger.info("Description  -> " + result.getMethod().getDescription());
  }

//   public void onTestStart(ITestResult result) {
//     // not implemented
//   }

  public void onFinish(ITestContext context) {
    logger.info("Test completed ------- !!! ");
  }


}
