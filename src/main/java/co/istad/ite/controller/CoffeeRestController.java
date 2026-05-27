package co.istad.ite.controller;


import co.istad.ite.model.entity.Coffee;
import co.istad.ite.model.repository.CoffeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/coffees")
public class CoffeeRestController {


    private final CoffeeRepository coffeeRepository;

    public CoffeeRestController(CoffeeRepository coffeeRepository){
        this.coffeeRepository = coffeeRepository;
    }

    @GetMapping()
    public Map<String, Object> getAllCoffees(){

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Get All Coffee Successfully");
        response.put("status", HttpStatus.OK);
        response.put("payload", coffeeRepository.getAllCoffees());

        return response;
    }
}
