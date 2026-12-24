CREATE TABLE merchants (
    id            BIGSERIAL PRIMARY KEY,
    name          VARCHAR(120) NOT NULL,
    api_key_hash  VARCHAR(64)  NOT NULL UNIQUE,
    webhook_url   VARCHAR(500),
    webhook_secret VARCHAR(100),
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE accounts (
    id          BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT      NOT NULL REFERENCES merchants(id),
    currency    CHAR(3)     NOT NULL,
    balance     BIGINT      NOT NULL DEFAULT 0 CHECK (balance >= 0),
    version     BIGINT      NOT NULL DEFAULT 0,
    status      VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_accounts_merchant ON accounts(merchant_id);

CREATE TABLE transactions (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    type            VARCHAR(20) NOT NULL,      -- TRANSFER, REFUND, DEPOSIT
    status          VARCHAR(20) NOT NULL,      -- COMPLETED, FAILED
    amount          BIGINT      NOT NULL CHECK (amount > 0),
    from_account_id BIGINT REFERENCES accounts(id),
    to_account_id   BIGINT REFERENCES accounts(id),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE ledger_entries (
    id          BIGSERIAL PRIMARY KEY,
    txn_id      UUID        NOT NULL REFERENCES transactions(id),
    account_id  BIGINT      NOT NULL REFERENCES accounts(id),
    direction   VARCHAR(6)  NOT NULL CHECK (direction IN ('DEBIT','CREDIT')),
    amount      BIGINT      NOT NULL CHECK (amount > 0),
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_ledger_account ON ledger_entries(account_id, created_at);
CREATE INDEX idx_ledger_txn ON ledger_entries(txn_id);