package ru.netology.loan_application.entity;

import jakarta.persistence.*;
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
@Table(name = "CREDITS")
@Entity
public class Credit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal loanAmount; // сумма кредита
    private Integer loanTerm;   // срок кредита
    private BigDecimal userIncome; // доход пользователя
    private BigDecimal creditLoan; // текущая кредитная нагрузка
    private Integer rating; // текущий кредитный рейтинг

    @Enumerated(EnumType.STRING)
    private CreditStatus status = CreditStatus.IN_PROCESSING;


}
