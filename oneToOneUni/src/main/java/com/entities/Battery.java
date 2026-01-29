package com.entities;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Battery {

	@Id
	int bid;
	int backup;
	String brand;
	
	public Battery() { }
	
	public Battery(int bid, int backup, String brand) {
		super();
		this.bid = bid;
		this.backup = backup;
		this.brand = brand;
	}
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public int getBackup() {
		return backup;
	}
	public void setBackup(int backup) {
		this.backup = backup;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
}
