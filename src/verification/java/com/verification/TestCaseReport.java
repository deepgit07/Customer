package com.verification;

public class TestCaseReport
{
    private String cadre;
    private String group;
    private String testClass;
    private String testCaseID;
    private String testCaseName;
    private String testCaseDescription;
    private String result;
    private String reasonForFailure;

    public String getCadre()
    {
	return cadre;
    }

    public void setCadre(String cadre)
    {
	this.cadre = cadre;
    }

    public String getGroup()
    {
	return group;
    }

    public void setGroup(String group)
    {
	this.group = group;
    }

    public String getTestClass()
    {
	return testClass;
    }

    public void setTestClass(String testClass)
    {
	this.testClass = testClass;
    }

    public String getTestCaseID()
    {
	return testCaseID;
    }

    public void setTestCaseID(String testCaseID)
    {
	this.testCaseID = testCaseID;
    }

    public String getTestCaseName()
    {
	return testCaseName;
    }

    public void setTestCaseName(String testCaseName)
    {
	this.testCaseName = testCaseName;
    }

    public String getTestCaseDescription()
    {
	return testCaseDescription;
    }

    public void setTestCaseDescription(String testCaseDescription)
    {
	this.testCaseDescription = testCaseDescription;
    }

    public String getResult()
    {
	return result;
    }

    public void setResult(String result)
    {
	this.result = result;
    }

    public String getReasonForFailure()
    {
	return reasonForFailure;
    }

    public void setReasonForFailure(String reasonForFailure)
    {
	this.reasonForFailure = reasonForFailure;
    }
}