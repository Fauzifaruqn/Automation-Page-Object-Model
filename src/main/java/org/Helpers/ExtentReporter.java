package org.Helpers;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.testng.IClass;
import org.testng.IReporter;
import org.testng.IResultMap;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.TestListenerAdapter;
import org.testng.xml.XmlSuite;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class ExtentReporter extends TestListenerAdapter implements IReporter
{
	private ExtentReports extent;
	
	public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory)
	{
		extent = new ExtentReports(System.getProperty("user.dir") + File.separator + "ExtentReportsTestNG.html", true);
		
		for (ISuite suite : suites)
		{
			Map<String, ISuiteResult> result = suite.getResults();
			
			for (ISuiteResult r : result.values())
			{
				ITestContext context = r.getTestContext();
				try
				{
					buildTestNodes(context.getFailedTests(), LogStatus.FAIL);
				}
				catch (IOException e)
				{
					e.printStackTrace();
				}
				try
				{
					buildTestNodes(context.getFailedConfigurations(), LogStatus.ERROR);
				}
				catch (IOException e)
				{
					e.printStackTrace();
				}
				try
				{
					buildTestNodes(context.getSkippedTests(), LogStatus.SKIP);
				}
				catch (IOException e)
				{
					e.printStackTrace();
				}
				try
				{
					buildTestNodes(context.getPassedTests(), LogStatus.PASS);
				}
				catch (IOException e)
				{
					e.printStackTrace();
				}
			}
		}
		
		extent.flush();
		extent.close();
	}
	
	private void buildTestNodes(IResultMap tests, LogStatus status) throws IOException
	{
		ExtentTest test;
		if (tests.size() > 0)
		{
			for (ITestResult result : tests.getAllResults())
			{
				test = extent.startTest(result.getMethod().getMethodName());
				
				for (String group : result.getMethod().getGroups())
					test.assignCategory(group);
				
				StringBuilder testExecutionLog = new StringBuilder("<pre>");
				Reporter.getOutput(result).forEach(item -> testExecutionLog.append(item + "\n"));
				
				if (result.getThrowable() != null)
				{
					testExecutionLog.append(String.format("\n\n-------Error Occurred---------\n\n%s", convertStackTraceToString(result.getThrowable())));
				}
				testExecutionLog.append("</pre>");
				test.log(status, testExecutionLog.toString());
				extent.endTest(test);
			}
		}
	}
	
	private String convertStackTraceToString(Throwable t)
	{
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		t.printStackTrace(pw);
		return sw.toString();
	}
	
	private Date getTime(long millis)
	{
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(millis);
		return calendar.getTime();
	}
	
	@Override
	public void onTestFailure(ITestResult iTestResult)
	{
		
	}
}