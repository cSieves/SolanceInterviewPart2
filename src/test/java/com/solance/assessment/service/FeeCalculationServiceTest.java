package com.solance.assessment.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Tests for FeeCalculationService.
 *
 * <p>Instructions: Implement these tests alongside your FeeCalculationService implementation. Use
 * Mockito to mock the FxRateProvider so tests don't depend on the static rate table.
 *
 * <p>Expected test pattern:
 *
 * <pre>{@code
 * @BeforeEach
 * void setUp() {
 *     fxRateProvider = mock(FxRateProvider.class);
 *     feeCalculationService = new FeeCalculationService(fxRateProvider);
 * }
 * }</pre>
 */
class FeeCalculationServiceTest {

  // TODO: Declare fields
  // private FeeCalculationService feeCalculationService;
  // private FxRateProvider fxRateProvider;

  @BeforeEach
  void setUp() {
    // TODO: Initialize mocks and service
  }

  @Nested
  @DisplayName("Domestic payments (same currency)")
  class DomesticPayments {

    @Test
    @DisplayName("should apply flat fee of 500 minor units")
    void shouldApplyFlatFee() {
      // Given: amount = 10000 (100.00 EUR), currency = "EUR", toCurrency = null
      // When:  calculateFee(10000, "EUR", null)
      // Then:  feeAmount = 500, totalAmount = 10500
      //        convertedAmount, exchangeRate, feePercentage should be null
    }

    @Test
    @DisplayName("should treat blank toCurrency as domestic")
    void shouldTreatBlankToCurrencyAsDomestic() {
      // Given: toCurrency = ""
      // Then:  flat fee applied, not percentage
    }

    @Test
    @DisplayName("should treat same fromCurrency and toCurrency as domestic")
    void shouldTreatSameCurrencyAsDomestic() {
      // Given: from = "EUR", to = "EUR"
      // Then:  flat fee applied
    }
  }

  @Nested
  @DisplayName("FX payments (cross-currency)")
  class FxPayments {

    @Test
    @DisplayName("should calculate percentage-based fee for FX payments")
    void shouldCalculatePercentageFee() {
      // Given: amount = 100000 (1000.00 EUR), from = "EUR", to = "GBP"
      //        mock rate = 0.856
      // When:  calculateFee(100000, "EUR", "GBP")
      // Then:  feeAmount   = round(100000 * 0.22 / 100) = 220
      //        totalAmount = 100220
      //        convertedAmount = round(100000 * 0.856) = 85600
      //        exchangeRate = 0.856
      //        feePercentage = 0.22
    }

    @Test
    @DisplayName("should include rate validity of 45 seconds")
    void shouldIncludeRateValidity() {
      // Then: rateValidForSeconds = 45
      //       rateRefreshedAt is not null and is recent
    }

    @Test
    @DisplayName("should populate toCurrency in response")
    void shouldPopulateToCurrency() {
      // Then: response.toCurrency = "GBP"
    }
  }

  @Nested
  @DisplayName("Error handling")
  class ErrorHandling {

    @Test
    @DisplayName("should reject zero amount")
    void shouldRejectZeroAmount() {
      // Then: PaymentException with INVALID_AMOUNT
    }

    @Test
    @DisplayName("should reject negative amount")
    void shouldRejectNegativeAmount() {
      // Then: PaymentException with INVALID_AMOUNT
    }

    @Test
    @DisplayName("should throw when FX currency pair is not supported")
    void shouldThrowForUnsupportedCurrencyPair() {
      // Given: mock returns Optional.empty()
      // Then: PaymentException with INVALID_CURRENCY
    }
  }
}
