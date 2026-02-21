package com.verification.msconfiguration;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpResponse.BodyHandlers;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;



@Tag("ServiceDiscovery")
@SpringBootTest(classes = ServiceRegistryVerification.class)
public class ServiceRegistryVerification {

String applicationName ="CustomerMS";

@Test
void serviceResgistryForCustomerMS() throws IOException, InterruptedException
{
	 HttpClient client = HttpClient.newBuilder().build();
     HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8500/v1/agent/health/service/name/"+applicationName)).build();
     HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
     Assertions.assertEquals(HttpStatus.SC_OK,response.statusCode());
}
}
