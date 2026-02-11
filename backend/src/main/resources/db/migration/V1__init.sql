CREATE TABLE users (
  id UUID PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  email VARCHAR(160) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL
);
CREATE TABLE categories (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  name VARCHAR(120) NOT NULL,
  type VARCHAR(20) NOT NULL
);
CREATE TABLE transactions (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  category_id UUID,
  date DATE NOT NULL,
  description VARCHAR(255) NOT NULL,
  amount NUMERIC(14,2) NOT NULL,
  kind VARCHAR(20) NOT NULL
);
CREATE TABLE credit_card_invoices (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  invoice_month VARCHAR(7) NOT NULL,
  due_date DATE NOT NULL,
  status VARCHAR(20) NOT NULL
);
CREATE TABLE credit_card_transactions (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  invoice_id UUID NOT NULL,
  category_id UUID,
  date DATE NOT NULL,
  description VARCHAR(255) NOT NULL,
  amount NUMERIC(14,2) NOT NULL,
  paid_status BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE TABLE fixed_bills (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  name VARCHAR(120) NOT NULL,
  amount NUMERIC(14,2) NOT NULL,
  due_day INT NOT NULL,
  start_date DATE NOT NULL
);
CREATE TABLE fixed_bill_payments (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  fixed_bill_id UUID NOT NULL,
  month VARCHAR(7) NOT NULL,
  status VARCHAR(20) NOT NULL,
  paid_at DATE
);
CREATE TABLE budgets (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL,
  month VARCHAR(7) NOT NULL,
  category_id UUID NOT NULL,
  planned_amount NUMERIC(14,2) NOT NULL
);

CREATE INDEX idx_categories_user_id ON categories(user_id);
CREATE INDEX idx_transactions_user_month ON transactions(user_id, date);
CREATE INDEX idx_invoice_user_month ON credit_card_invoices(user_id, invoice_month);
CREATE INDEX idx_fixed_payment_user_month ON fixed_bill_payments(user_id, month);
CREATE INDEX idx_budget_user_month ON budgets(user_id, month);
