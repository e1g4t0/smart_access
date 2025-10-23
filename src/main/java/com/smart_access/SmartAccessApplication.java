package com.smart_access;

import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.UserEntity;
import com.smart_access.repository.UserRepository;
import com.smart_access.service.UserSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Date;

@SpringBootApplication
@ComponentScan(basePackages = "com.smart_access")
public class SmartAccessApplication implements CommandLineRunner {

	@Autowired
	UserSerivce userSerivce;
	public static void main(String[] args) {
		SpringApplication.run(SmartAccessApplication.class, args);
		//System.out.println(new Date(System.currentTimeMillis()) + "   " + new Date(System.currentTimeMillis() + 5 * 60 * 60 * 1000));

	}

	@Override
	public void run(String... args) throws Exception {

//		userSerivce.create("firstname", "lastname", "middlename", "username", "password", "88005553535",
//				"mail@mail.com", new OrganizationEntity());
	}
}
