package Framework3.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG
{
    public static ExtentReports  getReportObject()
    {
        String path=System.getProperty("user.dir")+"\\reports\\index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("WEB Automation Result");
        reporter.config().setDocumentTitle("Test Result");

        ExtentReports extent=new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester","PARUCHURI PRASAD");
        return extent;
    }
}
