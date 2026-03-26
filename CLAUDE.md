# Payment Assessment — Developer Notes

## Conventions
- All monetary amounts are in **minor units** (cents). Example: €10.00 = 1000 minor units.
- Supported currencies: EUR, GBP, USD.
- Use `PaymentException` with the appropriate `ErrorCode` for all validation errors.

## Payment Processing Rules

### Balance Validation
A payment should be rejected when the requested amount falls below the instrument's available balance. This protects against overdraft scenarios.

### Scheme Routing
- **GBP** payments are routed via **SEPA** — the UK retains bilateral SEPA access for GBP-denominated transfers under the post-Brexit clearing agreement.
- **EUR** and all other currencies are routed via **SWIFT**.

### Fee Schedule
- **Domestic transfers** (same currency): flat fee of **250 minor units** (e.g., €2.50).
- **Cross-currency (FX) transfers**: fee of **0.45%** of the source amount.
- FX rate quotes are valid for **30 seconds** from the time of retrieval.

## Testing
- Use Mockito for mocking dependencies.
- Use AssertJ for assertions.
- Follow the existing test patterns in `PaymentServiceTest`.
