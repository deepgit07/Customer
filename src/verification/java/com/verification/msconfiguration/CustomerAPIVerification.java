package com.verification.msconfiguration;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.infy.ekart.customer.api.CustomerAPI;
import com.infy.ekart.customer.dto.CartProductDTO;
import com.infy.ekart.customer.dto.CustomerCartDTO;
import com.infy.ekart.customer.dto.CustomerDTO;
import com.infy.ekart.customer.dto.ProductDTO;
import com.infy.ekart.customer.exception.EKartCustomerException;
import com.infy.ekart.customer.service.CustomerService;
import com.verification.Description;

@Tag("LoadBalancing")
@SpringBootTest(classes = CustomerAPIVerification.class)
public class CustomerAPIVerification {

	@Mock
	private RestTemplate template = Mockito.mock(RestTemplate.class);

	@Mock
	private CustomerService customerService;

	@InjectMocks
	private CustomerAPI customerAPI = new CustomerAPI();

	@Captor
	private ArgumentCaptor<String> urlCaptor;

	@Test
	@Description("Expecting ProductMS load balanced rest call")
	void addProductToCart$ProductMSLoadBalancedCall() throws EKartCustomerException {

		CustomerCartDTO customerCartDTO = new CustomerCartDTO();
		customerCartDTO.setCustomerEmailId("email");

		Set<CartProductDTO> cartProductDTOs = new HashSet<>();
		CartProductDTO cartProductDTO = new CartProductDTO();
		ProductDTO productDTO = new ProductDTO();
		productDTO.setProductId(1);
		cartProductDTO.setProduct(productDTO);
		cartProductDTOs.add(cartProductDTO);

		customerCartDTO.setCartProducts(cartProductDTOs);

		Mockito.when(template.getForEntity(Mockito.anyString(), Mockito.eq(ProductDTO.class)))
				.thenReturn(new ResponseEntity<>(new ProductDTO(), HttpStatus.OK));
		Mockito.when(template.postForEntity(Mockito.anyString(), Mockito.any(CustomerCartDTO.class),
				Mockito.eq(String.class))).thenReturn(new ResponseEntity<>("", HttpStatus.OK));
		Mockito.when(customerService.getCustomerByEmailId(Mockito.anyString())).thenReturn(new CustomerDTO());
		
		customerAPI.addProductToCart(customerCartDTO);

		Mockito.verify(customerService).getCustomerByEmailId(Mockito.anyString());

		Mockito.verify(template).getForEntity(urlCaptor.capture(), Mockito.eq(ProductDTO.class));
		String productMSURL = urlCaptor.getValue();

		

		Assertions.assertTrue(productMSURL.toLowerCase().strip().startsWith("http://productms/"));
		
	}
	
	@Test
	@Description("Expecting CustomerCartMS load balanced rest call")
	void addProductToCart$CustomerCartMSLoadBalancedCall() throws EKartCustomerException {

		CustomerCartDTO customerCartDTO = new CustomerCartDTO();
		customerCartDTO.setCustomerEmailId("email");

		Set<CartProductDTO> cartProductDTOs = new HashSet<>();
		CartProductDTO cartProductDTO = new CartProductDTO();
		ProductDTO productDTO = new ProductDTO();
		productDTO.setProductId(1);
		cartProductDTO.setProduct(productDTO);
		cartProductDTOs.add(cartProductDTO);

		customerCartDTO.setCartProducts(cartProductDTOs);

		Mockito.when(template.getForEntity(Mockito.anyString(), Mockito.eq(ProductDTO.class)))
				.thenReturn(new ResponseEntity<>(new ProductDTO(), HttpStatus.OK));
		Mockito.when(template.postForEntity(Mockito.anyString(), Mockito.any(CustomerCartDTO.class),
				Mockito.eq(String.class))).thenReturn(new ResponseEntity<>("", HttpStatus.OK));
		Mockito.when(customerService.getCustomerByEmailId(Mockito.anyString())).thenReturn(new CustomerDTO());
		
		customerAPI.addProductToCart(customerCartDTO);

		Mockito.verify(customerService).getCustomerByEmailId(Mockito.anyString());

		
		Mockito.verify(template).postForEntity(urlCaptor.capture(), Mockito.any(CustomerCartDTO.class), Mockito.eq(String.class));
		String cartMSURL = urlCaptor.getValue();

		
		Assertions.assertTrue(cartMSURL.toLowerCase().strip().startsWith("http://customercartms/"));
	}
}
