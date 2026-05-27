package co.istad.ite.model.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Configuration
public class Coffee {
    private String code;
    private String name;
    private Double price;
    private Boolean isAvailable;


}
