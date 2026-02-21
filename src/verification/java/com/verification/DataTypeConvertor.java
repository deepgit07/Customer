package com.verification;

import org.dbunit.dataset.datatype.DataType;

public enum DataTypeConvertor
{
    CHARACTER(DataType.CHAR),
    DATE(DataType.DATE),
    DOUBLE(DataType.DOUBLE),
    INTEGER(DataType.INTEGER),
    BIGINT(DataType.BIGINT),
    VARCHAR(DataType.VARCHAR);

    private DataType dataType;

    private DataTypeConvertor(DataType dataType)
    {
	this.dataType = dataType;
    }

    public DataType getDataType()
    {
	return dataType;
    }
}