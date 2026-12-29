# wallet-cli

A console-based digital wallet built with pure Java (no external frameworks) to practice object-oriented programming, exact monetary arithmetic with `BigDecimal`, and business-rule validation.

## Features

- Account creation starting with a zero balance
- Deposits, withdrawals, and transfers between accounts
- Tiered fee calculation and per-operation limits
- Atomic failure handling: refused operations return `false` without modifying balances or transaction history
- Read-only transaction history (`extrato`) exposed via `Collections.unmodifiableList`, with `LocalDateTime` timestamps and separate `TAXA` entries

## Business Rules

| Operation | Limit per operation | Fee |
| :--- | :--- | :--- |
| Deposit (`depositar`) | Above R$ 0.00 (no cap) | Free |
| Withdrawal (`sacar`) | Above R$ 0.00 up to R$ 1,000.00 | Free up to R$ 500.00; R$ 2.00 flat above R$ 500.00 |
| Transfer (`transferir`) | Above R$ 0.00 up to R$ 5,000.00 | Free up to R$ 1,000.00; 1% above R$ 1,000.00 |

- Fees are always charged to the source account and logged as a separate `TAXA` transaction.
- Transfer recipients receive the full transfer amount.
- Percentage fees are rounded to 2 decimal places using `RoundingMode.HALF_UP`.
- Rejected scenarios include `null`, zero, or negative amounts, self-transfers, `null` destinations, limit violations, and insufficient funds (including fee coverage).

## Project Structure

```text
src/
├── TipoTransacao.java   # Enum defining transaction types
├── Transacao.java       # Immutable transaction entry (type, amount, description, timestamp)
├── Conta.java           # Account state, validation, fee rules, and transaction history
└── Main.java            # Manual test scenarios covering normal flows and edge cases
```

## How to Run

Requires a Java JDK installed. From the repository root:

```bash
javac -d bin src/*.java && java -cp bin Main
```

`Main.java` runs sequential and isolated scenarios verifying balances, fee rounding, rejected operations, and transaction counts.

