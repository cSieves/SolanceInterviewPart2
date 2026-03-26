package com.solance.assessment.service;

import com.solance.assessment.api.model.FeeQuoteResponse;
import org.springframework.stereotype.Service;

/**
 * Calculates payment fees for domestic and cross-currency (FX) payments.
 *
 * <h3>Domestic payments (same currency or toCurrency is null/blank):</h3>
 *
 * <ul>
 *   <li>Flat fee: {@value #FLAT_FEE_MINOR_UNITS} minor units (e.g., 5.00 EUR)
 *   <li>Total = amount + flat fee
 * </ul>
 *
 * <h3>FX payments (different source and target currencies):</h3>
 *
 * <ul>
 *   <li>Percentage-based fee: {@value #FX_FEE_PERCENTAGE}% of the amount
 *   <li>Exchange rate fetched from {@link FxRateProvider}
 *   <li>Converted amount = amount x rate (rounded)
 *   <li>Rate valid for {@value #RATE_VALID_FOR_SECONDS} seconds
 * </ul>
 */
@Service
public class FeeCalculationService {

  static final long FLAT_FEE_MINOR_UNITS = 500L;
  static final double FX_FEE_PERCENTAGE = 0.22;
  static final int RATE_VALID_FOR_SECONDS = 45;

  // TODO: inject FxRateProvider via constructor injection

  /**
   * Calculate fees for a payment.
   *
   * @param amount payment amount in minor units (must be positive)
   * @param fromCurrency source currency code (e.g., "EUR")
   * @param toCurrency target currency code — null or blank for domestic payments
   * @return fee calculation result
   * @throws com.solance.assessment.exception.PaymentException with INVALID_AMOUNT if amount is not
   *     positive or causes arithmetic overflow
   * @throws com.solance.assessment.exception.PaymentException with INVALID_CURRENCY if the FX
   *     currency pair is not supported
   */
  public FeeQuoteResponse calculateFee(long amount, String fromCurrency, String toCurrency) {
    // TODO: Implement this method
    //
    // 1. Validate that amount > 0
    //
    // 2. Determine if this is a domestic or FX payment:
    //    - Domestic: toCurrency is null, blank, or equals fromCurrency (case-insensitive)
    //    - FX: toCurrency differs from fromCurrency
    //
    // 3. For domestic payments:
    //    - fee = FLAT_FEE_MINOR_UNITS
    //    - total = amount + fee  (use Math.addExact to catch overflow)
    //    - return response with feeAmount and totalAmount only
    //
    // 4. For FX payments:
    //    - fee = Math.round(amount * FX_FEE_PERCENTAGE / 100.0)
    //    - total = amount + fee  (use Math.addExact to catch overflow)
    //    - rate = get from FxRateProvider (throw INVALID_CURRENCY if not found)
    //    - convertedAmount = Math.round(amount * rate)
    //    - return response with all fields populated including exchangeRate,
    //      feePercentage, rateValidForSeconds, and rateRefreshedAt

    throw new UnsupportedOperationException("Not implemented yet");
  }
}
