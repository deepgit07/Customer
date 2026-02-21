package com.verification;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ReportGenerator
{
    private static HandsOnResult handsOnResult;

    public static void generateReport(List<TestCaseReport> testCaseReports)
    {
	generateHandsOnReport(testCaseReports);
	writeReport();
    }

    private static void generateHandsOnReport(List<TestCaseReport> testCaseReports)
    {
	handsOnResult = new HandsOnResult();
	handsOnResult.setTestCaseReports(testCaseReports);
    }

    private static String getReportAsJSON(HandsOnResult handsOnResult)
    {
	Gson gson = new GsonBuilder().setPrettyPrinting()
				     .disableHtmlEscaping()
				     .create();

	return gson.toJson(handsOnResult);
    }

    private static void writeReport()
    {
	try (FileWriter finalReportfile = new FileWriter("HandsOnResult.json");)
	{
	    finalReportfile.write(getReportAsJSON(handsOnResult));
	    finalReportfile.flush();
	}
	catch (IOException ioException)
	{}
    }
}