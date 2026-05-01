package com.example.dao;

import com.example.dao.dao.UserDao;
import com.example.dao.entity.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DaoDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DaoDemoApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(UserDao userDao) {
        return args -> {
            System.out.println("=== DAO CRUD demo ===");

            User u = new User();
            u.setName("Alice");
            u.setEmail("alice@example.com");
            userDao.save(u);

            System.out.println("Saved: " + userDao.findAll());

            User found = userDao.findById(u.getId());
            found.setName("Alice Updated");
            userDao.update(found);
            System.out.println("After update: " + userDao.findById(found.getId()));

            userDao.delete(found.getId());
            System.out.println("After delete, all: " + userDao.findAll());
        };
    }
}
