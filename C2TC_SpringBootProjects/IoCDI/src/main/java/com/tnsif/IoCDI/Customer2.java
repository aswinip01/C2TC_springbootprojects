package com.tnsif.IoCDI;

import org.springframework.stereotype.Component;

@Component
public class Customer2 {
	private int id;
	private String sname;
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
		System.out.println("Customer 2 object printed");
	}
}
