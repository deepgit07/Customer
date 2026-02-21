package com.verification;

import java.util.List;

public class PMDReport
{
    private Integer formatVersion;
    private String pmdVersion;
    private String timestamp;
    private List<PMDReportFile> files;
    private List<PMDReportFile> suppressedViolations;
    private List<?> processingErrors;
    private List<?> configurationErrors;

    public Integer getFormatVersion()
    {
	return formatVersion;
    }

    public void setFormatVersion(Integer formatVersion)
    {
	this.formatVersion = formatVersion;
    }

    public String getPmdVersion()
    {
	return pmdVersion;
    }

    public void setPmdVersion(String pmdVersion)
    {
	this.pmdVersion = pmdVersion;
    }

    public String getTimestamp()
    {
	return timestamp;
    }

    public void setTimestamp(String timestamp)
    {
	this.timestamp = timestamp;
    }

    public List<PMDReportFile> getFiles()
    {
	return files;
    }

    public void setFiles(List<PMDReportFile> files)
    {
	this.files = files;
    }

    public List<PMDReportFile> getSuppressedViolations()
    {
	return suppressedViolations;
    }

    public void setSuppressedViolations(List<PMDReportFile> suppressedViolations)
    {
	this.suppressedViolations = suppressedViolations;
    }

    public List<?> getProcessingErrors()
    {
	return processingErrors;
    }

    public void setProcessingErrors(List<?> processingErrors)
    {
	this.processingErrors = processingErrors;
    }

    public List<?> getConfigurationErrors()
    {
	return configurationErrors;
    }

    public void setConfigurationErrors(List<?> configurationErrors)
    {
	this.configurationErrors = configurationErrors;
    }
}