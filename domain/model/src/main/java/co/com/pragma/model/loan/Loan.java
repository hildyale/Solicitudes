package co.com.pragma.model.loan;
import co.com.pragma.model.exceptions.DomainException;
import lombok.*;
import reactor.core.publisher.Mono;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Loan {

    private static final String MISSING_FIELDS = "Required fields are missing";

    private Long id;
    private Long amount;
    private Long term;
    private String userDni;
    private Long stateId;
    private Long typeId;
    private Long userId;

    public Mono<Loan> validateFieldsWhenCreating(){
        try {
            this.validateField(this.amount);
            this.validateField(this.term);
            this.validateField(this.userDni);
            this.validateField(this.typeId);
            return Mono.just(this);
        } catch (DomainException e){
           return Mono.error(e);
        }
    }

    private void validateField(String campo){
        if(campo == null || campo.trim().isEmpty()){
            throw new DomainException(MISSING_FIELDS);
        }
    }

    private void validateField(Long campo){
        if(campo == null){
            throw new DomainException(MISSING_FIELDS);
        }
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", amount=" + amount +
                ", term=" + term +
                ", userDni='" + userDni + '\'' +
                ", stateId=" + stateId +
                ", typeId=" + typeId +
                ", userId=" + userId +
                '}';
    }
}
