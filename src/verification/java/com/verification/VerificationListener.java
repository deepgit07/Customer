package com.verification;

import java.util.ArrayList;
import java.util.List;

import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.TestExecutionResult.Status;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

public class VerificationListener implements TestExecutionListener
{
    private List<TestCaseReport> testCaseReportList;

    private TestCaseReport testCaseReport;

    @Override
    public void testPlanExecutionStarted(TestPlan testPlan)
    {
	testCaseReportList = new ArrayList<>();
    }

    @Override
    public void executionStarted(TestIdentifier testIdentifier)
    {
	if (testIdentifier.isTest()
	    && testIdentifier.getParentId()
			     .get()
			     .startsWith("[engine:junit-jupiter]/[class:com.verification."))
	{
	    String displayName = testIdentifier.getDisplayName();

	    testCaseReport = new TestCaseReport();

	    if (displayName.startsWith("STC") || displayName.startsWith("XSTC"))
	    {
		testCaseReport.setCadre("Structural");
	    }
	    else if (displayName.startsWith("LTC")
		     || displayName.startsWith("XLTC"))
	    {
		testCaseReport.setCadre("Logical");
	    }
	    else if (displayName.startsWith("CATC")
		     || displayName.startsWith("XCATC"))
	    {
		testCaseReport.setCadre("Code Analysis");
	    }
	    else if (displayName.startsWith("MSTC")
			     || displayName.startsWith("XMSTC"))
	    {
			testCaseReport.setCadre("Micro Service");
	    }

	    testCaseReport.setGroup(!testIdentifier.getTags()
						   .isEmpty() ? testIdentifier.getTags()
									      .iterator()
									      .next()
									      .getName()
							      : null);

	    testCaseReport.setTestClass(displayName.split("^[X]?(S|L|CA|MS)TC[0-9]*-")[1].split("[.]")[0]);

	    testCaseReport.setTestCaseID(displayName.split("[|]")[0].strip());

	    testCaseReport.setTestCaseName(displayName.split("[|]")[1].strip());

	    String[] displayNameChunks = displayName.split("[|]");

	    if (displayNameChunks.length >= 3)
	    {
		if (!"null".equals(displayNameChunks[2].strip()))
		{
		    testCaseReport.setTestCaseDescription(displayNameChunks[2].strip());

		    if (displayNameChunks.length == 4
			&& !"null".equals(displayNameChunks[3].strip()))
		    {
			testCaseReport.setTestCaseDescription(testCaseReport.getTestCaseDescription()
									    .concat(" | ")
									    .concat(displayNameChunks[3].strip()));
		    }
		}
	    }
	}
    }

    @Override
    public void executionFinished(TestIdentifier testIdentifier,
				  TestExecutionResult testExecutionResult)
    {
	if (testIdentifier.isTest()
	    && testIdentifier.getParentId()
			     .get()
			     .startsWith("[engine:junit-jupiter]/[class:com.verification."))
	{
	    if (Status.SUCCESSFUL.equals(testExecutionResult.getStatus()))
	    {
		testCaseReport.setResult("Pass");
	    }
	    else if (Status.FAILED.equals(testExecutionResult.getStatus()))
	    {
		testCaseReport.setResult("Fail");

		testExecutionResult.getThrowable()
				   .ifPresent(throwable -> testCaseReport.setReasonForFailure(throwable.toString()));
	    }

	    testCaseReportList.add(testCaseReport);
	}
    }

    @Override
    public void testPlanExecutionFinished(TestPlan testPlan)
    {
	if (!testCaseReportList.isEmpty())
	{
	    ReportGenerator.generateReport(testCaseReportList);
	}
    }
}
