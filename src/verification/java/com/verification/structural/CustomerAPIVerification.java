package com.verification.structural;

import javax.validation.Valid;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.infy.ekart.customer.api.CustomerAPI;
import com.infy.ekart.customer.dto.CustomerCartDTO;
import com.verification.Description;
import com.verification.NotEvaluated;

@Tag("API")
@NotEvaluated
public class CustomerAPIVerification {

	@Test
	void addProductToCart() throws NoSuchMethodException {
		Assertions.assertEquals(ResponseEntity.class,
				CustomerAPI.class.getDeclaredMethod("addProductToCart", CustomerCartDTO.class).getReturnType());
	}

	@Test
	@Description("Expecting 'PostMapping' annotation")
	void addProductToCart$PostMappingAnnotation() throws NoSuchMethodException {
		PostMapping postMappingAnnotation = CustomerAPI.class
				.getDeclaredMethod("addProductToCart", CustomerCartDTO.class).getDeclaredAnnotation(PostMapping.class);

		if (postMappingAnnotation != null) {
			Assertions.assertTrue(postMappingAnnotation.value()[0].matches("[/]?customercarts/add-product"));
		} else {
			Assertions.assertTrue(CustomerAPI.class.getDeclaredMethod("addProductToCart", CustomerCartDTO.class)
					.getDeclaredAnnotation(RequestMapping.class).value()[0].matches("[/]?customercarts/add-product"));

			Assertions.assertEquals(RequestMethod.POST,
					CustomerAPI.class.getDeclaredMethod("addProductToCart", CustomerCartDTO.class)
							.getDeclaredAnnotation(RequestMapping.class).method()[0]);
		}
	}
	@Test
	@Description("Expecting  'customerCartDTO' parameter")
	void addProductToCart$CustomerCartDTOParameter() throws NoSuchMethodException {
		Assertions.assertEquals("customerCartDTO",
				CustomerAPI.class.getDeclaredMethod("addProductToCart", CustomerCartDTO.class).getParameters()[0]
						.getName());
	}
	@Test
	@Description("Expecting 'Valid' annotation in 'customerCartDTO' parameter")
	void addProductToCart$CustomerCartDTOParameterValidAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(
				CustomerAPI.class.getDeclaredMethod("addProductToCart", CustomerCartDTO.class).getParameters()[0]
						.isAnnotationPresent(Valid.class));
	}

	@Test
	@Description("Expecting 'RequestBody' annotation in 'bookingDTO' parameter")
	void addProductToCart$CustomerCartDTOParameterRequestBodyAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(
				CustomerAPI.class.getDeclaredMethod("addProductToCart", CustomerCartDTO.class).getParameters()[0]
						.isAnnotationPresent(RequestBody.class));
	}

}
