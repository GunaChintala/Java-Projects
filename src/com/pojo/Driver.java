package com.pojo;

public class Driver {
	int driverId;
	String driverName;
	int totalDistance;
	String category;
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public int getDriverId() {
		return driverId;
	}
	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}
	public int getTotalDistance() {
		return totalDistance;
	}
	public void setTotalDistance(int totalDistance) {
		this.totalDistance = totalDistance;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return "Driver [driverName=" + driverName + ", driverId=" + driverId + ", totalDistance=" + totalDistance
				+ ", category=" + category + "]";
	}
	public Driver(int driverId, String driverName, int totalDistance, String category) {
		super();
		this.driverId = driverId;
		this.driverName = driverName;
		this.totalDistance = totalDistance;
		this.category = category;
	}
	
}
