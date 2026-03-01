package com.piyuandjava;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("piyu.xml");

		// scope ---> singleton (defult) 
		// eka obj sathi ekch velya constructer call hote 
		// mahnun context(obj)   cha hashcode value 1 ch ahe 

		Car car1 = context.getBean(Car.class);
		System.out.println(car1.hashCode());   // 

		Car car2 = context.getBean(Car.class);
		System.out.println(car2.hashCode());
	}
}
