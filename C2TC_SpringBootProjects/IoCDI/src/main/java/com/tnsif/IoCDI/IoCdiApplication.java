package com.tnsif.IoCDI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class IoCdiApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext var = SpringApplication.run(IoCdiApplication.class, args);
		
		
		  Customer1 c1=var.getBean(Customer1.class);
		  c1.show();
		  Customer1 c2=var.getBean(Customer1.class);
		  c2.show();
		 
	}

}
