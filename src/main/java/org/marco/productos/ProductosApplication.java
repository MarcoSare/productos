package org.marco.productos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductosApplication {

    public static void main(String[] args) {

        //System.out.println("DB_URL = " + System.getProperty("DB_URL"));
        SpringApplication.run(ProductosApplication.class, args);
    }

}
