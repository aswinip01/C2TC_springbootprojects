package com.tnsif.IoCDI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value="prototype")
public class Customer1 {
	private int id;
	private String sname;
	
	@Autowired
	Customer2 cust2;
	@Autowired
	Customer3 cust3;
	
	public Customer1() {
		System.out.println("Customer1 class constructor....");
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public void show()
	{
		System.out.println("Customer 1 object printed");
		cust2.show();
		cust3.show();
	}
}
