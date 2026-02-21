package com.verification;

import java.util.List;

public class PMDReportFile
{
    private String filename;
    private List<PMDReportViolation> violations;

    public String getFilename()
    {
	return filename;
    }

    public void setFilename(String filename)
    {
	this.filename = filename;
    }

    public List<PMDReportViolation> getViolations()
    {
	return violations;
    }

    public void setViolations(List<PMDReportViolation> violations)
    {
	this.violations = violations;
    }
}