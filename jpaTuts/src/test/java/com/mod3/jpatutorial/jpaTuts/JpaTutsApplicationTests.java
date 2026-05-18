package com.mod3.jpatutorial.jpaTuts;

import com.mod3.jpatutorial.jpaTuts.entities.ProductEntity;
import com.mod3.jpatutorial.jpaTuts.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class JpaTutsApplicationTests {

	@Autowired
    ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository(){
		ProductEntity productEntity = ProductEntity.builder()
				.sku("Nestle23")
				.title("Nestle Chocolate")
				.price(BigDecimal.valueOf(121.2))
				.quantity(12)
				.build();
		ProductEntity saveProductEntity=productRepository.save(productEntity);
		System.out.println(saveProductEntity);
	}

	@Test
	void getRepository(){
		List<ProductEntity> productEntities = productRepository.findByTitle("Nestle",null);
		//System.out.println(productEntities);
	}



}
