package ru.netology.loan_application.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditDecisionEvent implements Serializable {
    private Long id;
    private Boolean decision;
}
