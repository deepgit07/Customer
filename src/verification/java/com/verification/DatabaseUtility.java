package com.verification;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.apache.commons.io.IOUtils;
import org.dbunit.dataset.Column;
import org.dbunit.dataset.DataSetException;
import org.dbunit.dataset.DefaultTable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DatabaseUtility
{
    @PersistenceContext
    private EntityManager entityManager;

    @Value("${spring.datasource.url}")
    private String dataSourceURL;

    @Value("${spring.datasource.username}")
    private String userName;

    @Value("${spring.datasource.password}")
    private String password;

    @Transactional
    public void executeUpdateQueryFromFile(String fileName) throws FileNotFoundException, IOException
    {
	String queries = IOUtils.toString(DatabaseUtility.class.getClassLoader()
							       .getResourceAsStream(fileName),
					  Charset.defaultCharset());

	Arrays.stream(queries.split(";"))
	      .forEach(query -> entityManager.createNativeQuery(query.strip())
					     .executeUpdate());
    }

    @Transactional
    public void executeUpdateQuery(String query)
    {
	entityManager.createNativeQuery(query.strip()).executeUpdate();
    }

    @Transactional
    public void executeUpdateQuery(List<String> queries)
    {
	queries.forEach(query -> this.executeUpdateQuery(query));
    }

    public DefaultTable getTable(String tableName) throws SQLException, DataSetException
    {
	DefaultTable defaultTable = null;

	String sqlQuery = "SELECT * FROM ".concat(tableName);

	try (Connection connection = DriverManager.getConnection(dataSourceURL,
								 userName,
								 password);
	     Statement statement = connection.createStatement())
	{
	    ResultSet resultSet = statement.executeQuery(sqlQuery);

	    ResultSetMetaData resultSetMetaData = resultSet.getMetaData();

	    Column[] columns = new Column[resultSetMetaData.getColumnCount()];

	    for (int columnNumber = 1; columnNumber <= resultSetMetaData.getColumnCount(); ++columnNumber)
	    {
		columns[columnNumber
			- 1] = new Column(resultSetMetaData.getColumnName(columnNumber),
					  DataTypeConvertor.valueOf(resultSetMetaData.getColumnTypeName(columnNumber))
							   .getDataType());
	    }

	    defaultTable = new DefaultTable(tableName, columns);

	    while (resultSet.next())
	    {
		List<Object> row = new ArrayList<>();

		for (Column column : columns)
		{
		    row.add(resultSet.getObject(column.getColumnName()));
		}

		defaultTable.addRow(row.toArray());
	    }
	}

	return defaultTable;
    }

    @Transactional
    public DefaultTable removeRows(DefaultTable expectedTable,
				   List<Integer> rowIndices) throws DataSetException
    {
	DefaultTable updatedTable = new DefaultTable(expectedTable.getTableMetaData()
								  .getTableName(),
						     expectedTable.getTableMetaData()
								  .getColumns());

	Column[] columns = expectedTable.getTableMetaData().getColumns();

	for (int rowNumber = 0; rowNumber < expectedTable.getRowCount(); ++rowNumber)
	{
	    List<Object> rows = new ArrayList<Object>();

	    if (!rowIndices.contains(rowNumber))
	    {
		for (Column column : columns)
		{
		    rows.add(expectedTable.getValue(rowNumber,
						    column.getColumnName()));
		}

		updatedTable.addRow(rows.toArray());
	    }
	}

	return updatedTable;
    }

    public void displayTable(DefaultTable defaultTable) throws DataSetException
    {
	System.out.println(String.format("%nDisplaying the rows of %s",
					 defaultTable.getTableMetaData()
						     .getTableName()
						     .toUpperCase()));

	Column[] columns = defaultTable.getTableMetaData().getColumns();

	for (int rowNumber = 0; rowNumber < defaultTable.getRowCount(); ++rowNumber)
	{
	    for (Column column : columns)
	    {
		System.out.print(String.format(" %s",
					       defaultTable.getValue(rowNumber,
								     column.getColumnName())));
	    }

	    System.out.println();
	}
    }

    public Boolean checkEquality(DefaultTable expectedTable,
				 DefaultTable actualTable) throws DataSetException
    {
	if (expectedTable == actualTable || expectedTable.equals(actualTable))
	{
	    return true;
	}
	else if (expectedTable == null || actualTable == null)
	{
	    return false;
	}
	else if (!expectedTable.getTableMetaData()
			       .getTableName()
			       .equalsIgnoreCase(actualTable.getTableMetaData()
							    .getTableName()))
	{
	    return false;
	}
	else if (expectedTable.getRowCount() != actualTable.getRowCount())
	{
	    return false;
	}
	else if (expectedTable.getTableMetaData()
			      .getColumns().length != actualTable.getTableMetaData()
								 .getColumns().length)
	{
	    return false;
	}
	else
	{
	    Column[] columns = expectedTable.getTableMetaData().getColumns();

	    for (int rowNumber = 0; rowNumber < expectedTable.getRowCount(); ++rowNumber)
	    {
		for (Column column : columns)
		{
		    Object expectedTableCellValue = expectedTable.getValue(rowNumber,
									   column.getColumnName());

		    Object actualTableCellValue = actualTable.getValue(rowNumber,
								       column.getColumnName());

		    if (expectedTableCellValue == null
			&& actualTableCellValue != null)
		    {
			return false;
		    }
		    else if (expectedTableCellValue != null
			     && actualTableCellValue != null)
		    {
			if (LocalDate.class.equals(expectedTableCellValue.getClass()))
			{
			    if (!Date.valueOf((LocalDate) expectedTableCellValue)
				     .equals(actualTableCellValue))
			    {
				return false;
			    }
			}
			else if (LocalTime.class.equals(expectedTableCellValue.getClass()))
			{
			    if (!Time.valueOf((LocalTime) expectedTableCellValue)
				     .equals(actualTableCellValue))
			    {
				return false;
			    }
			}
			else if (LocalDateTime.class.equals(expectedTableCellValue.getClass()))
			{
			    if (!Timestamp.valueOf((LocalDateTime) expectedTableCellValue)
					  .equals(actualTableCellValue))
			    {
				return false;
			    }
			}
			else if (!expectedTableCellValue.equals(actualTableCellValue))
			{
			    return false;
			}
		    }
		}
	    }
	}

	return true;
    }
}