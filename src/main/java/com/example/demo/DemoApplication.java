package com.example.demo;

import com.example.demo.model.Address;
import com.example.demo.model.Employe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLOutput;

@SpringBootApplication

public class DemoApplication {

	public static void main(String[] args) {



		Employe emp=new Employe();

		emp.id = 101;
		emp.name = "Sakesh";
		emp.Email="sakesh@gmail.com";

		Address add=new Address();
		add.Street="gandhi";
		add.district="satya sai";
		emp.address=add;
		System.out.println(emp);
		System.out.println(add);
		add.Street="nehuru";
		add.district="delhi";
		System.out.println(emp);
		System.out.println(add);

	}
}
