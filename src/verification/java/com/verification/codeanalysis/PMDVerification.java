package com.verification.codeanalysis;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.google.gson.Gson;
import com.verification.PMDReport;
import com.verification.PMDReportFile;
import com.verification.PMDReportViolation;

import net.sourceforge.pmd.PMD;
import net.sourceforge.pmd.PMDConfiguration;

@Tag("PMD")
class PMDVerification
{
    @Test
    void codingStandards() throws IOException
    {
	String sourceCodePath = new File("src/").getAbsolutePath();
	String ruleSetPath = new File("RuleSet_v6.23.0.xml").getPath();
	String reportFormat = "json";

	PrintStream originalOutputStream = System.out;
	ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	System.setOut(new PrintStream(outputStream));

	PMDConfiguration pmdConfiguration = new PMDConfiguration();
	pmdConfiguration.setInputPaths(sourceCodePath);
	pmdConfiguration.setRuleSets(ruleSetPath);
	pmdConfiguration.setReportFormat(reportFormat);
	pmdConfiguration.setShowSuppressedViolations(true);

	PMD.doPMD(pmdConfiguration);

	System.setOut(originalOutputStream);
	outputStream.close();

	PMDReport pmdReport = new Gson().fromJson(outputStream.toString(),
						  PMDReport.class);

	List<PMDReportFile> files = pmdReport.getFiles();
	List<PMDReportFile> suppressedViolations = pmdReport.getSuppressedViolations();

	assertTrue(files.isEmpty(),
		   String.format(files.size() == 1 ? "%d file contains violation(s)! %s"
						   : "%d files contain violation(s)! %s",
				 files.size(),
				 violationMessageGenerator(files)));

	assertTrue(suppressedViolations.isEmpty(),
		   String.format(suppressedViolations.size() == 1 ? "%d file contains suppressed violation(s)! %s"
								  : "%d files contain suppressed violation(s)! %s",
				 suppressedViolations.size(),
				 violationMessageGenerator(suppressedViolations)));
    }

    private String violationMessageGenerator(List<PMDReportFile> pmdReportFiles)
    {
	String violationMessages = "";

	for (PMDReportFile pmdReportFile : pmdReportFiles)
	{
	    Matcher matcher = Pattern.compile("([A-Z][a-zA-Z]*\\.java$)")
				     .matcher(pmdReportFile.getFilename());

	    if (matcher.find())
	    {
		violationMessages = violationMessages.concat("File Name: ")
						     .concat(matcher.group(1));
	    }

	    for (PMDReportViolation pmdReportViolation : pmdReportFile.getViolations())
	    {
		violationMessages = violationMessages.concat(" - ")
						     .concat(pmdReportViolation.getRule())
						     .concat(" : ")
						     .concat(pmdReportViolation.getDescription());

		if (pmdReportViolation.getSuppressiontype() != null)
		{
		    violationMessages = violationMessages.concat(" : ")
							 .concat("Suppressed by ")
							 .concat(pmdReportViolation.getSuppressiontype());
		}
	    }

	    violationMessages = violationMessages.concat(" | ");
	}

	return violationMessages.strip();
    }
}