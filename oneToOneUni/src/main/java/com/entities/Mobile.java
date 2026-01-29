package com.entities;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Mobile {
	@Id
	int mid;
	int battery;
	String name;
	String brand;
	public Battery getBat() {
		return bat;
	}
	public void setBat(Battery bat) {
		this.bat = bat;
	}
	@OneToOne
	Battery bat;
	
	public Mobile() {
		
	}
	public Mobile(int mid, int battery, String name, String brand) {
		super();
		this.mid = mid;
		this.battery = battery;
		this.name = name;
		this.brand = brand;
	}
	
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public int getBattery() {
		return battery;
	}
	public void setBattery(int battery) {
		this.battery = battery;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	

}
