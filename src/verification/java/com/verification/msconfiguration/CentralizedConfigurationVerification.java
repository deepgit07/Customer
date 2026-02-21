package com.verification.msconfiguration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.env.MockEnvironment;
import org.springframework.mock.env.MockPropertySource;
import com.verification.Description;
import com.verification.NotEvaluated;
import com.verification.YAMLReaderUtility;

@Tag("CentralizedConfig")
@SpringBootTest(classes = { CentralizedConfigurationVerification.class, YAMLReaderUtility.class })
public class CentralizedConfigurationVerification {

	private List<String> propertiesToFind;

	@Autowired
	private YAMLReaderUtility yAMLReaderUtility;
	
	String applicationName ="CustomerMS";

	public CentralizedConfigurationVerification() {
		propertiesToFind = new ArrayList<>();
//		propertiesToFind.add("spring.datasource.url");

		propertiesToFind.add("spring.datasource.username");
		propertiesToFind.add("spring.datasource.password");
//		propertiesToFind.add("server.servlet.context-path");

	}

	@Test
	@Description("Expecting spring.datasource properties not present in application.properties file")
	void applicationProperties() throws FileNotFoundException, IOException {
		try {
			Properties properties = new Properties();
			properties.load(new FileInputStream("src/main/resources/application.properties"));

			MockPropertySource propertySource = new MockPropertySource(properties);

			MockEnvironment mockEnvironment = Mockito.spy(MockEnvironment.class);
			mockEnvironment.getPropertySources().addLast(propertySource);

			for (String property : propertiesToFind) {
				Assertions.assertNull(mockEnvironment.getProperty(property));

			}
		} catch (FileNotFoundException exception) {
			Boolean fileFound = false;
			Boolean fileExpected = false;
			Assertions.assertEquals(fileExpected, fileFound);
		}

	}
    
	@NotEvaluated
	@Test
	@Description("Expecting spring.datasource properties not present in application.yml file")
	void applicationYaml() throws FileNotFoundException, IOException {
		try {
			Boolean result = yAMLReaderUtility.findProperties(propertiesToFind, "src/main/resources/application.yml",
					"ANY");

			Assertions.assertFalse(result);
		} catch (FileNotFoundException exception) {
			Boolean fileFound = false;
			Boolean fileExpected = false;
			Assertions.assertEquals(fileExpected, fileFound);
		}

	}

	@Test
	@Description("Expecting spring.datasource properties not present in bootstrap.yml file")
	void bootstrapYaml() throws FileNotFoundException, IOException {
		try {
			Boolean result = yAMLReaderUtility.findProperties(propertiesToFind, "src/main/resources/bootstrap.yml",
					"ANY");
			Assertions.assertFalse(result);
		} catch (FileNotFoundException exception) {
			Boolean fileFound = false;
			Boolean fileExpected = true;
			Assertions.assertEquals(fileExpected, fileFound);
		}

	}

	
	@Test
	@Description("Expecting Server Application Name to be CustomerMS in bootsrap yaml")
	void serverApplicationName() throws FileNotFoundException, IOException {
		try {
			List<String> propertiesToFind = new ArrayList<>();
         propertiesToFind.add("spring.application.name="+applicationName);

			Boolean result = yAMLReaderUtility.findProperties(propertiesToFind, "src/main/resources/bootstrap.yml",
					"ALL");
			Assertions.assertTrue(result);
		} catch (FileNotFoundException exception) {
			Boolean fileFound = false;
			Boolean fileExpected = true;
			Assertions.assertEquals(fileExpected, fileFound);
		}

	}

	@Test
	@Description("Expecting CustomerMS config in consul")
	void consulProperty() throws FileNotFoundException, IOException, InterruptedException {
		
		 HttpClient client = HttpClient.newBuilder().build();
	     HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8500/v1/kv/config/"+applicationName+"/?keys")).build();
	     HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
	     Assertions.assertEquals(HttpStatus.SC_OK,response.statusCode());
	}

}
