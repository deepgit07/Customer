package com.verification.msconfiguration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import com.infy.ekart.customer.CustomerConfig;
import com.verification.Description;


@Tag("LoadBalancing")
@SpringBootTest(classes = { CustomerConfigVerification.class })
public class CustomerConfigVerification {
    
	
	@Test
	@Description("Expecting load balanced annotation")
	void restTemplateBean$LoadBalancedAnnotation() throws NoSuchMethodException, NoSuchFieldException, SecurityException {
		
		
		Assertions.assertTrue(CustomerConfig.class.getDeclaredMethod("restTemplate").isAnnotationPresent(LoadBalanced.class));
		Assertions.assertTrue(CustomerConfig.class.getDeclaredMethod("restTemplate").isAnnotationPresent(Bean.class));
		Assertions.assertEquals(CustomerConfig.class.getDeclaredMethod("restTemplate").getReturnType(),RestTemplate.class);
		
	}
	
}
