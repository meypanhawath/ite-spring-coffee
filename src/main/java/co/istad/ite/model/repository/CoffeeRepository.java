package co.istad.ite.model.repository;

import co.istad.ite.model.entity.Coffee;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CoffeeRepository {

    List<Coffee> coffees = new ArrayList<>(
            List.of(coffee1(), coffee2(),coffee3(),coffee4())
    );

    @Bean
    public Coffee coffee1(){
        Coffee coffee1 = new Coffee("1001", "Americano", 1.3, true);
        return coffee1;
    }

    @Bean
    public Coffee coffee2(){
        Coffee coffee2 = new Coffee("1002", "Cappuccino", 1.1, false);
        return coffee2;
    }

    public Coffee coffee3(){
        Coffee coffee3 = new Coffee("1003", "Latte", 1.2, false);
        return coffee3;
    }

    public Coffee coffee4(){
        Coffee coffee4 = new Coffee("1004", "Matcha", 1.2, true);
        return coffee4;
    }

    public List<Coffee> getAllCoffees(){
        return coffees;
    }


}
