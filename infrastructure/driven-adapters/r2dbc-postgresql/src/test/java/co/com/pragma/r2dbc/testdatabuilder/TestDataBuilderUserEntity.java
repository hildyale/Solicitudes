package co.com.pragma.r2dbc.testdatabuilder;

import co.com.pragma.r2dbc.entity.LoanEntity;

import java.math.BigInteger;
import java.time.LocalDate;

public class TestDataBuilderUserEntity {

    private final BigInteger id;
    private final String nombre;
    private final String apellido;
    private final String email;
    private final String dni;
    private final Long telefono;
    private final Long salarioBase;
    private final LocalDate fechaNacimiento;
    private final String direccion;

    public TestDataBuilderUserEntity() {
        this.id = BigInteger.valueOf(1L);
        this.nombre = "Alejandro";
        this.apellido = "Isaza";
        this.email = "hola@hellokitty.com";
        this.dni = "c123";
        this.telefono = 2312332324L;
        this.salarioBase = 15000000L;
        this.fechaNacimiento = LocalDate.now();
        this.direccion = "carrera 77 # 90 - 27";
    }

    public LoanEntity build() {
        return new LoanEntity(id, nombre, apellido, email, dni, telefono, salarioBase, fechaNacimiento, direccion);
    }
}
