CREATE TABLE IF NOT EXISTS CREDITS (
    id BIGSERIAL PRIMARY KEY,
    loan_amount DECIMAL(10, 2) NOT NULL,
    loan_term BIGINT NOT NULL,
    user_income DECIMAL(10, 2) NOT NULL,
    credit_loan DECIMAL(10, 2) NOT NULL,
    rating BIGINT,
    status VARCHAR(20)
);






