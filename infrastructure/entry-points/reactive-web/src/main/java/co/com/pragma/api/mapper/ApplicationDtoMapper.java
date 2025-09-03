package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.LoanDto;
import co.com.pragma.model.loan.Loan;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApplicationDtoMapper {

    LoanDto toResponse(Loan user);

    Loan toModel(LoanDto loanDto);
}
