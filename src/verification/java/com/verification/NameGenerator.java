package com.verification;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.DisplayNameGenerator;

public class NameGenerator extends DisplayNameGenerator.Standard
{
    private Map<String, Integer> currentTestCaseIDMap = new HashMap<String, Integer>();

    @Override
    public String generateDisplayNameForClass(Class<?> testClass)
    {
	return testClass.getSimpleName().split("Verification")[0];
    }

    @Override
    public String generateDisplayNameForMethod(Class<?> testClass,
					       Method testMethod)
    {
	String testClassName = testClass.getSimpleName()
					.split("Verification")[0];

	currentTestCaseIDMap.compute(testClass.getPackageName()
					      .concat(".")
					      .concat(testClassName),
				     (key, value) -> (value == null) ? 1
								     : ++value);

	String displayName = generateDisplayName(testClass, testClassName,
						 testMethod);

	if (testMethod.isAnnotationPresent(Description.class))
	{
	    String description = testMethod.getAnnotation(Description.class)
					   .value();

	    if (!description.isBlank())
	    {
		displayName += " | " + description;
	    }
	}

	return displayName;
    }

    private String generateDisplayName(Class<?> testClass, String testClassName,
				       Method testMethod)
    {
	Integer currentTestCaseID = currentTestCaseIDMap.get(testClass.getPackageName()
								      .concat(".")
								      .concat(testClassName));

	String displayName = "TC" + currentTestCaseID + "-" + testClassName
			     + "." + testMethod.getName().split("[$]")[0]
			     + " | ";

	switch (testClass.getPackageName())
	{
	    case "com.verification.structural":
	    {
		displayName = "S".concat(displayName)
				 .concat("Verifying the structure of ")
				 .concat(testMethod.getName().split("[$]")[0]);

		break;
	    }

	    case "com.verification.logical":
	    {
		displayName = "L".concat(displayName)
				 .concat("Verifying the functionality of ")
				 .concat(testMethod.getName().split("[$]")[0]);

		break;
	    }

	    case "com.verification.codeanalysis":
	    {
		displayName = "CA".concat(displayName)
				  .concat("Verifying the code for adherence to ")
				  .concat(camelToPascal(testMethod.getName()
								  .split("[$]")[0]));

		break;
	    }
	    case "com.verification.msconfiguration":
	    {
		displayName = "MS".concat(displayName)
				  .concat("Verifying the content of ")
				  .concat(camelToPascal(testMethod.getName()
								  .split("[$]")[0]));

		break;
	    }
	}

	if (testMethod.isAnnotationPresent(NotEvaluated.class)
	    || testClass.isAnnotationPresent(NotEvaluated.class))
	{
	    displayName = "X".concat(displayName);
	}

	return displayName;
    }

    private String camelToPascal(String camelCasedString)
    {
	String convertedString = "";

	for (Character character : camelCasedString.toCharArray())
	{
	    if (character >= 'A' && character <= 'Z')
	    {
		convertedString += " " + Character.toLowerCase(character);
	    }
	    else
	    {
		convertedString += character;
	    }
	}

	return convertedString;
    }
}