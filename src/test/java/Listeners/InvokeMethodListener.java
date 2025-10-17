package Listeners;

import Pages.P02_LandingPage;
import Utilities.Utility;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

import java.io.IOException;

import static DriverFactory.DriverFactory.getDriver;

public class InvokeMethodListener implements IInvokedMethodListener {

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (testResult.getStatus() == ITestResult.FAILURE) {
            try {
                Utility.takeScreenShot(getDriver(), testResult.getName());
                Utility.takeFullScreenShot(getDriver(), new P02_LandingPage(getDriver()).getNumberOfSeleceted());//kda msmya elscreenshot b esm eltest
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
