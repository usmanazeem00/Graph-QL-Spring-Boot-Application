package com.example.demo.service;

import com.example.demo.model.Person;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    @Cacheable(value = "personCache", key = "#id")
    public Person getPerson(int id) {
        System.out.println("Fetching from DATABASE (not cache)...");

        Person p = new Person();
        p.setId(id);
        p.setName("User-" + id);

        return p;
    }
}
