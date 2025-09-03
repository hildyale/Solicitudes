package co.com.pragma.api.testdatabuilder;

import co.com.pragma.api.dto.LoanDto;

public class TestDataBuilderLoanDto {

    private Long amount;
    private Long term;
    private String userDni;
    private Long typeId;

    public TestDataBuilderLoanDto() {
        this.amount = 5000000L;
        this.term = 12L;
        this.userDni = "c123";
        this.typeId = 1L;
    }

    public TestDataBuilderLoanDto userDni(String dni){
        this.userDni = userDni;
        return this;
    }

    public LoanDto build() {
        return new LoanDto(amount, term, userDni, typeId);
    }
}
