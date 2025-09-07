package co.com.tanos.model.application;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class User {
    private String email;
    private String nombre;
    private BigDecimal salarioBase;
}
