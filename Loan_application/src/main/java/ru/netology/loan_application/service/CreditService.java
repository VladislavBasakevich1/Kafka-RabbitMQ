package ru.netology.loan_application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.netology.loan_application.DTO.CreditRequest;
import ru.netology.loan_application.entity.Credit;
import ru.netology.loan_application.event.CreditDecisionEvent;
import ru.netology.loan_application.event.CreditEvent;
import ru.netology.loan_application.model.CreditStatus;
import ru.netology.loan_application.repository.CreditRepository;

@Service
@RequiredArgsConstructor
public class CreditService {

    private final CreditRepository creditRepository;
    private final KafkaTemplate<String, CreditEvent> kafkaTemplate;

    @Value("${spring.kafka.template.default-topic}")
    private String kafkaTopicName;

    public Long CreateCredit(CreditRequest request) {
        Credit credit = new Credit();
        BeanUtils.copyProperties(request, credit);
        credit = creditRepository.save(credit);

        CreditEvent event = new CreditEvent(
                credit.getId(),
                credit.getLoanAmount(),
                credit.getLoanTerm(),
                credit.getUserIncome(),
                credit.getCreditLoan(),
                credit.getRating()
        );
        kafkaTemplate.send(kafkaTopicName, event);
        return credit.getId();
    }

    public CreditStatus getCreditStatus(Long id) {
        return creditRepository.findById(id)
                .map(Credit::getStatus)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue.name}")
    public void handlerCreditDecision(CreditDecisionEvent event) {
        creditRepository.findById(event.getId()).ifPresent(credit -> {
            credit.setStatus(event.getDecision() ?
                    CreditStatus.APPROVED : CreditStatus.REJECTED);
            creditRepository.save(credit);
        });
    }
}
