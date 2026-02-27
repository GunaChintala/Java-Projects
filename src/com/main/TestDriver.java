package com.main;

import java.util.ArrayList;
import java.util.List;

import com.pojo.Driver;
import com.service.Travel;

public class TestDriver {
	public static void main(String[] args) {
		Driver driver1 = new Driver(1,"Guna",1000,"car");
		Driver driver2= new Driver(2,"Vardhan",4000,"Lorry");
		Driver driver3 = new Driver(3,"Chintala",1000,"Bus");
		Driver driver4 = new Driver(4,"Fayaz",1000,"Auto");
		Driver driver5 = new Driver(5,"Kalyan",1000,"car");
		Travel travel=new Travel();
//		System.out.println(carDriver);
		
		List<Driver> drivers=new ArrayList<>();
		drivers.add(driver1);
		drivers.add(driver2);
		drivers.add(driver3);
		drivers.add(driver4);
		drivers.add(driver5);
		String byDriverId=travel.retriveByDriverId(drivers,2);
		System.out.println(byDriverId);
		
		
		int retriveCountOfDriver = travel.retriveCountOfDriver(drivers,"car");
		System.out.println(retriveCountOfDriver);
		
		List<Driver> retriveDriver = travel.retriveDriver(drivers,"car");
		System.out.println(retriveDriver);
		
		Driver result=travel.RetriveMaximumDistanceTravelledDriver(drivers);
		System.out.println(result);
	}

	
}
