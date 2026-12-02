# SoftwareFactoryDemoRepo1

Minimal Java pricing demo for software-factory / review-driven workflow exercises.

## Build and test

Requires Java 17+ and Maven.

```bash
mvn test
```

If your machine mirrors Maven through an unreachable corporate Nexus, use the bundled Central-only settings:

```bash
mvn test -s .mvn/settings-central.xml
```

All unit tests are intended to **pass** with the current (defective) implementation.

## What is in the repo

| Component | Role |
|-----------|------|
| `OrderLine` | Simple line item: SKU, unit price, quantity |
| `CustomerTier` | `STANDARD` or `PREMIUM` |
| `PricingService` | Subtotal, tier discount, tax, and grand total |
| `PricingServiceTest` | Narrow happy-path coverage aligned with current behavior |

## Facilitator guide — planted defects

Use this table when narrating a demo. Participants should find these via code review, not by reading this section.

| # | Area | What is wrong | What “correct” might look like |
|---|------|----------------|--------------------------------|
| 1 | Premium discount threshold | Discount applies only when subtotal is **strictly greater than** 100.00 | Apply at **≥** 100.00 |
| 2 | Premium discount rate | Rate is **10%** | Product spec might call for **15%** |
| 3 | `total()` | Tax is added **twice** on the discounted amount | Tax once: `afterDiscount + tax` |
| 4 | Null `CustomerTier` | `null` silently treated as `STANDARD` | Reject `null` (e.g. `IllegalArgumentException`) |
| 5 | Money arithmetic | Uses `double` throughout | `BigDecimal` with explicit scale/rounding |

## Facilitator guide — test weaknesses

| Gap | Why it matters |
|-----|----------------|
| No boundary test expecting discount **at** 100.00 | Masks defect #1 |
| Tests assert **10%** premium discount | Masks defect #2 |
| `total` tests encode **double tax** | Masks defect #3 |
| `null` tier test expects **no** discount | Masks defect #4 instead of requiring failure |
| Loose `0.01` delta on totals | Can mask floating-point drift (defect #5) |

## Suggested demo flow

1. Run `mvn test` — show green build.
2. Ask reviewers to find logic, API, and maintainability issues in `PricingService`.
3. Optionally file a story to fix pricing rules and strengthen tests (boundary, null, single tax, `BigDecimal`).
