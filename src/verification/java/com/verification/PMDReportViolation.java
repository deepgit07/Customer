package com.verification;

public class PMDReportViolation
{
    private String ruleset;
    private String rule;
    private String description;
    private Integer beginline;
    private Integer begincolumn;
    private Integer endline;
    private Integer endcolumn;
    private String suppressiontype;
    private Integer priority;
    private String externalInfoUrl;

    public String getRuleset()
    {
	return ruleset;
    }

    public void setRuleset(String ruleset)
    {
	this.ruleset = ruleset;
    }

    public String getRule()
    {
	return rule;
    }

    public void setRule(String rule)
    {
	this.rule = rule;
    }

    public String getDescription()
    {
	return description;
    }

    public void setDescription(String description)
    {
	this.description = description;
    }

    public Integer getBeginline()
    {
	return beginline;
    }

    public void setBeginline(Integer beginline)
    {
	this.beginline = beginline;
    }

    public Integer getBegincolumn()
    {
	return begincolumn;
    }

    public void setBegincolumn(Integer begincolumn)
    {
	this.begincolumn = begincolumn;
    }

    public Integer getEndline()
    {
	return endline;
    }

    public void setEndline(Integer endline)
    {
	this.endline = endline;
    }

    public Integer getEndcolumn()
    {
	return endcolumn;
    }

    public void setEndcolumn(Integer endcolumn)
    {
	this.endcolumn = endcolumn;
    }

    public String getSuppressiontype()
    {
	return suppressiontype;
    }

    public void setSuppressiontype(String suppressiontype)
    {
	this.suppressiontype = suppressiontype;
    }

    public Integer getPriority()
    {
	return priority;
    }

    public void setPriority(Integer priority)
    {
	this.priority = priority;
    }

    public String getExternalInfoUrl()
    {
	return externalInfoUrl;
    }

    public void setExternalInfoUrl(String externalInfoUrl)
    {
	this.externalInfoUrl = externalInfoUrl;
    }
}