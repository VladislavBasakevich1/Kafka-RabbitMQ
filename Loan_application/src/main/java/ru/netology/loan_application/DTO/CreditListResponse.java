package ru.netology.loan_application.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.netology.loan_application.model.CreditStatus;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditListResponse {

    private Long id;
    private BigDecimal loanAmount; // сумма кредита
    private Integer loanTerm;   // срок кредита
    private BigDecimal userIncome; // доход пользователя
    private BigDecimal creditLoan; // текущая кредитная нагрузка
    private Integer rating; // текущий кредитный рейтинг
    private CreditStatus status; // статус кредита


}
