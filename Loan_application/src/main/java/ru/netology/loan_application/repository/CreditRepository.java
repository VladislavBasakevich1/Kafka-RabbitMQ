package ru.netology.loan_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.loan_application.entity.Credit;

@Repository
public interface CreditRepository extends JpaRepository<Credit, Long> {

}
