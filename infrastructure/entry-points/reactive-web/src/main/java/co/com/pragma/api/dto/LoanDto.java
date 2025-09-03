package co.com.pragma.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class LoanDto {

    public Long amount;
    public Long term;
    public String userDni;
    public Long typeId;

}
