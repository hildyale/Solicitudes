package co.com.pragma.r2dbc.entity;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigInteger;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "loan_types")
public class LoanTypeEntity {

    @Id
    public Long id;

    public String name;
    public Long minAmount;
    public Long maxAmount;
    public Double interestRate;
    public String automaticValidation;

}
