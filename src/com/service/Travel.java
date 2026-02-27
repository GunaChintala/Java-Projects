package com.service;

import java.util.ArrayList;
import java.util.List;

import com.pojo.Driver;

public class Travel {

	public boolean isCarDriver(Driver driver) {
		return "car".equalsIgnoreCase(driver.getCategory());
	}
	
	
	public String retriveByDriverId( List<Driver> drivers,int id) {
		for(Driver driver:drivers) {
			if(driver.getDriverId()==id) {
				return "Driver name is "+ driver.getDriverName() +" Belonging to the category "+ driver.getCategory() +" traveled  "
						+ driver.getTotalDistance()+"KM so far";
			}
		}
		return "No Driver Matched ";
	}
	
	
	public int retriveCountOfDriver(List<Driver> drivers,String category) {
		int count=0;
		for(Driver driver:drivers) {
			if(driver.getCategory().equals(category)) {
				count++;
			}
		}
		return count;
	}
	
	
	public List<Driver> retriveDriver(List<Driver> drivers,String category){
		List<Driver> result=new ArrayList<>();
		for(Driver driver:drivers) {
			if(driver.getCategory().equals(category)) {
				result.add(driver);
			}
		}
		return result;
	}
	
	public Driver RetriveMaximumDistanceTravelledDriver(List<Driver> drivers) {
		Driver maxDriver=drivers.get(0);
		double maxDistance=drivers.get(0).getTotalDistance();
		for(Driver driver:drivers) {
			if(driver.getTotalDistance()>maxDistance) {
				maxDistance=driver.getTotalDistance();
				maxDriver=driver;
			}
		}
		return maxDriver;
	}
}
