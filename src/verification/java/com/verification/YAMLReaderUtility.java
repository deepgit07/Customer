package com.verification;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.yaml.snakeyaml.Yaml;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class YAMLReaderUtility {

	public Boolean findProperties(List<String> propertiesToFind, String fileLocation, String allOrAny)
			throws FileNotFoundException {
		allOrAny = allOrAny.equalsIgnoreCase("ALL") ? "ALL" : "ANY";
		String value="";
		InputStream inputStream = new FileInputStream(fileLocation);
		Yaml yaml = new Yaml();
		Map<String, Object> data = yaml.load(inputStream);
		Boolean status = false;
		Boolean valueFound=false;
		// Checking if any of property given in proper or slight proper yaml format
		if (allOrAny.equals("ANY")) {
			for (String property : propertiesToFind) {
				int count = 0;
				String[] propertyParts = property.split("[.]");
				for (int i = 0; i < propertyParts.length; ++i) {
					if (data.toString().contains(propertyParts[i])) {
						count++;
					}
				}
				if (count == propertyParts.length) {
					{
						status = true;
						break;
					}
				}

			}
		} 
		// Checking if all the properties are  given in proper format
		else {

			int propertyCount = 0;
			for (String property : propertiesToFind) {

				String[] propertyParts = property.split("[.]");
				String[] lastPropertyAndValue= propertyParts[propertyParts.length-1].split("[=]");
				
				if(lastPropertyAndValue.length >1)
				{propertyParts[propertyParts.length-1]=lastPropertyAndValue[0];
				value=lastPropertyAndValue[1];
					
				}
				Object object = new Object();
				int count = 0;
				if (data.containsKey(propertyParts[0])) {
					count = 1;
					object = data.get(propertyParts[0]);
					
				}
				else if (data.containsKey(propertyParts[0] + "." + propertyParts[1]))

				{
					count = 2;
					object = data.get(propertyParts[0] + "." + propertyParts[1]);
					
				} else {
					

					break;
				}
				int temp = count;
				
				ObjectMapper oMapper = new ObjectMapper();
				for (int i = temp; i < propertyParts.length; ++i) {
				Map<String,Object> tempMap=	oMapper.convertValue(object, Map.class);
					
					if (tempMap.containsKey(propertyParts[i])) {
						object = tempMap.get(propertyParts[i]);
						count++;
					}
					if(i==propertyParts.length-1 && value!="")
					{
						valueFound=object.toString().equals(value);
					    System.out.println(valueFound);
					}
				}

				if (count == propertyParts.length) {

					propertyCount = propertyCount + 1;
					
				}
			}

			
				if (propertyCount == propertiesToFind.size()) {
					status = true;
				}
			
		}
		if( value=="")
		{	return status;
		}
		else
		{
			return status && valueFound;
		
		}
	}
}
