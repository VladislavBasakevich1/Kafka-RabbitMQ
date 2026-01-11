package ru.netology.loan_application.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditEvent implements Serializable {
    private Long id;
    private BigDecimal loanAmount;
    private Integer loanTerm;
    private BigDecimal userIncome;
    private BigDecimal creditLoan;
    private Integer rating;

}
