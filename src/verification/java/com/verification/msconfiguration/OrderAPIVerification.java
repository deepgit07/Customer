package com.verification.msconfiguration;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.infy.ekart.customer.api.OrderAPI;
import com.infy.ekart.customer.dto.CartProductDTO;
import com.infy.ekart.customer.dto.OrderDTO;
import com.infy.ekart.customer.dto.OrderStatus;
import com.infy.ekart.customer.dto.OrderedProductDTO;
import com.infy.ekart.customer.dto.ProductDTO;
import com.infy.ekart.customer.exception.EKartCustomerException;
import com.infy.ekart.customer.service.OrderService;
import com.verification.Description;

@Tag("LoadBalancing")
@SpringBootTest(classes = OrderAPIVerification.class)
public class OrderAPIVerification {

	@Mock
	private Environment environment;

	@Mock
	private RestTemplate template = Mockito.mock(RestTemplate.class);

	@Mock
	private OrderService orderService;

	@InjectMocks
	private OrderAPI orderAPI = new OrderAPI();

	@Captor
	private ArgumentCaptor<String> urlCaptor;

	@Test
	@Description("Expecting CustomerCartMS load balanced rest call")
	void placeOrder$CustomerCartMSLoadBalancedCall() throws EKartCustomerException {

		OrderDTO orderDTO = new OrderDTO();
		orderDTO.setCustomerEmailId("email");

		Mockito.when(template.getForEntity(Mockito.anyString(), Mockito.eq(CartProductDTO[].class)))
				.thenReturn(new ResponseEntity<>(new CartProductDTO[] {}, HttpStatus.OK));
		Mockito.doNothing().when(template).delete(Mockito.anyString());

		Mockito.when(orderService.placeOrder(Mockito.any(OrderDTO.class))).thenReturn(1);

		orderAPI.placeOrder(orderDTO);

		Mockito.verify(template).getForEntity(urlCaptor.capture(), Mockito.eq(CartProductDTO[].class));
		String cartMSURL = urlCaptor.getValue();

		Mockito.verify(template).delete(urlCaptor.capture());
		String cartMSURL1 = urlCaptor.getValue();

		Mockito.verify(orderService).placeOrder(Mockito.any(OrderDTO.class));

		Assertions.assertTrue(cartMSURL.toLowerCase().strip().startsWith("http://customercartms/"));
		Assertions.assertTrue(cartMSURL1.toLowerCase().strip().startsWith("http://customercartms/"));
	}

	@Test
	@Description("Expecting ProductMS load balanced rest call")
	void getOrderDetails$ProductMSLoadBalancedCall() throws EKartCustomerException {

		OrderDTO orderDTO = new OrderDTO();
		OrderedProductDTO orderedProductDTO = new OrderedProductDTO();
		ProductDTO productDTO = new ProductDTO();
		productDTO.setProductId(1);
		orderedProductDTO.setProduct(productDTO);
		orderDTO.setOrderedProducts(List.of(orderedProductDTO));

		Mockito.when(orderService.getOrderDetails(Mockito.anyInt())).thenReturn(orderDTO);
		Mockito.when(template.getForEntity(Mockito.anyString(), Mockito.eq(ProductDTO.class)))
				.thenReturn(new ResponseEntity<>(new ProductDTO(), HttpStatus.OK));

		orderAPI.getOrderDetails(1);

		Mockito.verify(orderService).getOrderDetails(Mockito.anyInt());

		Mockito.verify(template).getForEntity(urlCaptor.capture(), Mockito.eq(ProductDTO.class));
		String url = urlCaptor.getValue();

		Assertions.assertTrue(url.toLowerCase().strip().startsWith("http://productms/"));

	}

	@Test
	@Description("Expecting ProductMS load balanced rest call")
	void getOrdersOfCustomer$ProductMSLoadBalancedCall() throws EKartCustomerException {

		OrderDTO orderDTO = new OrderDTO();
		OrderedProductDTO orderedProductDTO = new OrderedProductDTO();
		ProductDTO productDTO = new ProductDTO();
		productDTO.setProductId(1);
		orderedProductDTO.setProduct(productDTO);
		orderDTO.setOrderedProducts(List.of(orderedProductDTO));

		Mockito.when(orderService.findOrdersByCustomerEmailId(Mockito.anyString())).thenReturn(List.of(orderDTO));
		Mockito.when(template.getForEntity(Mockito.anyString(), Mockito.eq(ProductDTO.class)))
				.thenReturn(new ResponseEntity<>(new ProductDTO(), HttpStatus.OK));

		orderAPI.getOrdersOfCustomer("email");

		Mockito.verify(orderService).findOrdersByCustomerEmailId(Mockito.anyString());

		Mockito.verify(template).getForEntity(urlCaptor.capture(), Mockito.eq(ProductDTO.class));
		String url = urlCaptor.getValue();

		Assertions.assertTrue(url.toLowerCase().strip().startsWith("http://productms/"));
	}

	@Test
	@Description("Expecting ProductMS load balanced rest call")
	void updateOrderAfterPayment$ProductMSLoadBalancedCall() throws EKartCustomerException {

		OrderDTO orderDTO = new OrderDTO();
		OrderedProductDTO orderedProductDTO = new OrderedProductDTO();
		ProductDTO productDTO = new ProductDTO();
		productDTO.setProductId(1);
		orderedProductDTO.setProduct(productDTO);
		orderedProductDTO.setQuantity(1);
		orderDTO.setOrderedProducts(List.of(orderedProductDTO));

		Mockito.doNothing().when(orderService).updateOrderStatus(Mockito.anyInt(), Mockito.any(OrderStatus.class));

		Mockito.when(orderService.getOrderDetails(Mockito.anyInt())).thenReturn(orderDTO);

		Mockito.doNothing().when(template).put(Mockito.anyString(), Mockito.anyInt());

		orderAPI.updateOrderAfterPayment(1, "TRANSACTION_SUCCESS");

		Mockito.verify(orderService).updateOrderStatus(Mockito.anyInt(), Mockito.any(OrderStatus.class));
		Mockito.verify(orderService).getOrderDetails(Mockito.anyInt());
		Mockito.verify(template).put(urlCaptor.capture(), Mockito.anyInt());
		String url = urlCaptor.getValue();

		Assertions.assertTrue(url.toLowerCase().strip().startsWith("http://productms/"));

	}

}
