package com.example.Spring_Boot_1_Bean.Demo;

public class Employee {

	private int eid;
	private String ename;
	private double esal;
	private String city;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEsal() {
		return esal;
	}
	public void setEsal(double esal) {
		this.esal = esal;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Employee(int eid, String ename, double esal, String city) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.city = city;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + ", city=" + city + "]";
	}
	
}
