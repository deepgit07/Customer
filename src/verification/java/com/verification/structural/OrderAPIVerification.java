package com.verification.structural;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.infy.ekart.customer.api.OrderAPI;
import com.infy.ekart.customer.dto.OrderDTO;
import com.verification.Description;
import com.verification.NotEvaluated;

@Tag("API")
@NotEvaluated
public class OrderAPIVerification {

	@Test
	void placeOrder() throws NoSuchMethodException {
		Assertions.assertEquals(ResponseEntity.class,
				OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class).getReturnType());
	}

	@Test
	@Description("Expecting 'PostMapping' annotation")
	void placeOrder$PostMappingAnnotation() throws NoSuchMethodException {
		PostMapping postMappingAnnotation = OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class)
				.getDeclaredAnnotation(PostMapping.class);

		if (postMappingAnnotation != null) {
			Assertions.assertTrue(postMappingAnnotation.value()[0].matches("[/]?place-order"));
		} else {
			Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class)
					.getDeclaredAnnotation(RequestMapping.class).value()[0].matches("[/]?place-order"));

			Assertions.assertEquals(RequestMethod.POST, OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class)
					.getDeclaredAnnotation(RequestMapping.class).method()[0]);
		}
	}
	
	@Test
	@Description("Expecting 'order' parameter")
	void placeOrder$OrderParameter() throws NoSuchMethodException {
		Assertions.assertEquals("order",OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class).getParameters()[0]
				.getName());
	}


	@Test
	@Description("Expecting 'Valid' annotation in 'order' parameter")
	void placeOrder$OrderParameterValidAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class).getParameters()[0]
				.isAnnotationPresent(Valid.class));
	}

	@Test
	@Description("Expecting 'RequestBody' annotation in 'order' parameter")
	void placeOrder$OrderParameterRequestBodyAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("placeOrder", OrderDTO.class).getParameters()[0]
				.isAnnotationPresent(RequestBody.class));
	}

	@Test
	void getOrderDetails() throws NoSuchMethodException {
		Assertions.assertEquals(ResponseEntity.class,
				OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class).getReturnType());
	}

	@Test
	@Description("Expecting 'GetMapping' annotation")
	void getOrderDetails$GetMappingAnnotation() throws NoSuchMethodException {
		GetMapping getMappingAnnotation = OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class)
				.getDeclaredAnnotation(GetMapping.class);

		if (getMappingAnnotation != null) {
			Assertions.assertTrue(getMappingAnnotation.value()[0].matches("[/]?order/\\{orderId\\}"));
		} else {
			Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class)
					.getDeclaredAnnotation(RequestMapping.class).value()[0].matches("[/]?order/\\{orderId\\}"));

			Assertions.assertEquals(RequestMethod.GET,
					OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class)
							.getDeclaredAnnotation(RequestMapping.class).method()[0]);
		}
	}
	
	
	@Test
	@Description("Expecting  'orderId' parameter")
	void getOrderDetails$OrderIdParameter() throws NoSuchMethodException {
		Assertions.assertEquals("orderId",OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class).getParameters()[0]
				.getName());
	}

	@Test
	@Description("Expecting 'NotNull' annotation in 'orderId' parameter")
	void getOrderDetails$OrderIdParameterNotNullAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class).getParameters()[0]
				.isAnnotationPresent(NotNull.class));
	}

	@Test
	@Description("Expecting 'PathVariable' annotation in 'orderId' parameter")
	void getOrderDetails$OrderIdParameterPathVariableAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("getOrderDetails", Integer.class).getParameters()[0]
				.isAnnotationPresent(PathVariable.class));
	}

	@Test
	void getOrdersOfCustomer() throws NoSuchMethodException {
		Assertions.assertEquals(ResponseEntity.class,
				OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class).getReturnType());
	}

	@Test
	@Description("Expecting 'GetMapping' annotation")
	void getOrdersOfCustomer$GetMappingAnnotation() throws NoSuchMethodException {
		GetMapping getMappingAnnotation = OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class)
				.getDeclaredAnnotation(GetMapping.class);

		if (getMappingAnnotation != null) {
			Assertions.assertTrue(getMappingAnnotation.value()[0].matches("[/]?customer/\\{customerEmailId\\}/orders"));
		} else {
			Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class)
					.getDeclaredAnnotation(RequestMapping.class).value()[0]
							.matches("[/]?customer/\\{customerEmailId\\}/orders"));

			Assertions.assertEquals(RequestMethod.GET,
					OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class)
							.getDeclaredAnnotation(RequestMapping.class).method()[0]);
		}
	}
	@Test
	@Description("Expecting 'customerEmailId' parameter")
	void getOrdersOfCustomer$CustomerEmailIdParameter() throws NoSuchMethodException {
		Assertions.assertEquals("customerEmailId",OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class).getParameters()[0]
				.getName());
	}
	@Test
	@Description("Expecting 'Pattern' annotation in 'customerEmailId' parameter")
	void getOrdersOfCustomer$CustomerEmailIdParameterPatternAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class).getParameters()[0]
				.isAnnotationPresent(Pattern.class));
	}

	@Test
	@Description("Expecting 'PathVariable' annotation in 'customerEmailId' parameter")
	void getOrdersOfCustomer$CustomerEmailIdParameterPathVariableAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("getOrdersOfCustomer", String.class).getParameters()[0]
				.isAnnotationPresent(PathVariable.class));
	}

	@Test
	void updateOrderAfterPayment() throws NoSuchMethodException {
		Assertions.assertEquals(Void.TYPE, OrderAPI.class
				.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class).getReturnType());
	}

	@Test
	@Description("Expecting 'PutMapping' annotation")
	void updateOrderAfterPayment$PutMappingAnnotation() throws NoSuchMethodException {
		PutMapping putMappingAnnotation = OrderAPI.class
				.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
				.getDeclaredAnnotation(PutMapping.class);

		if (putMappingAnnotation != null) {
			Assertions
					.assertTrue(putMappingAnnotation.value()[0].matches("[/]?order/\\{orderId\\}/update/order-status"));
		} else {
			Assertions
					.assertTrue(OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
							.getDeclaredAnnotation(RequestMapping.class).value()[0]
									.matches("[/]?order/\\{orderId\\}/update/order-status"));

			Assertions.assertEquals(RequestMethod.PUT,
					OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
							.getDeclaredAnnotation(RequestMapping.class).method()[0]);
		}
	}
    
	
	@Test
	@Description("Expecting 'orderId' parameter")
	void updateOrderAfterPayment$OrderIdParameter() throws NoSuchMethodException {
		Assertions.assertEquals("orderId",OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
				.getParameters()[0].getName());
	}
	@Test
	@Description("Expecting 'NotNull' annotation in 'orderId' parameter")
	void updateOrderAfterPayment$OrderIdParameterNotNullAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
				.getParameters()[0].isAnnotationPresent(NotNull.class));
	}

	@Test
	@Description("Expecting 'PathVariable' annotation in 'orderId' parameter")
	void updateOrderAfterPayment$OrderIdParameterPathVariableAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
				.getParameters()[0].isAnnotationPresent(PathVariable.class));
	}
	@Test
	@Description("Expecting 'transactionStatus' parameter")
	void updateOrderAfterPayment$TransactionStatusParameter() throws NoSuchMethodException {
		Assertions.assertEquals("transactionStatus",OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
				.getParameters()[1].getName());
	}
	@Test
	@Description("Expecting 'RequestBody' annotation in 'transactionStatus' parameter")
	void updateOrderAfterPayment$TransactionStatusParameterRequestBodyAnnotation() throws NoSuchMethodException {
		Assertions.assertTrue(OrderAPI.class.getDeclaredMethod("updateOrderAfterPayment", Integer.class, String.class)
				.getParameters()[1].isAnnotationPresent(RequestBody.class));
	}

}
