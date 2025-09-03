package co.com.pragma.usecase.user.testdatabuilder;

import co.com.pragma.model.loan.Loan;

public class TestDataBuilderLoan {

    private Long id;
    private Long amount;
    private Long term;
    private String userDni;
    private Long stateId;
    private Long typeId;
    private Long userId;

    public TestDataBuilderLoan() {
        this.id = 1L;
        this.amount = 5000000L;
        this.term = 12L;
        this.userDni = "c123";
        this.stateId = 1L;
        this.typeId = 1L;
        this.userId = 1L;
    }

    public TestDataBuilderLoan userDni(String dni){
        this.userDni = dni;
        return this;
    }

    public TestDataBuilderLoan amount(Long amount){
        this.amount = amount;
        return this;
    }

    public TestDataBuilderLoan term(Long term){
        this.term = term;
        return this;
    }

    public TestDataBuilderLoan typeId(Long typeId){
        this.typeId = typeId;
        return this;
    }

    public Loan build() {
        return new Loan(id, amount, term, userDni, stateId, typeId, userId);
    }
}
