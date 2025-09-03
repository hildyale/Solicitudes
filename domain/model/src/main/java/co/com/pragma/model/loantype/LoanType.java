package co.com.pragma.model.loantype;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanType {

    public Long id;
    public String name;
    public Long minAmount;
    public Long maxAmount;
    public Double interestRate;
    public String automaticValidation;

}
