package com.solance.assessment.service;

import com.solance.assessment.domain.Transaction;
import com.solance.assessment.domain.TransactionStatus;
import com.solance.assessment.exception.ErrorCode;
import com.solance.assessment.exception.PaymentException;
import com.solance.assessment.repository.TransactionRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

  private final TransactionRepository transactionRepository;

  public TransactionService(TransactionRepository transactionRepository) {
    this.transactionRepository = transactionRepository;
  }

  public Optional<Transaction> getTransaction(UUID transactionId) {
    return transactionRepository.findById(transactionId);
  }

  public List<Transaction> getTransactionsByClientId(UUID clientId) {
    return transactionRepository.findByClientId(clientId);
  }

  /**
   * Progress a transaction to a new status.
   *
   * <p>Valid transitions:
   *
   * <ul>
   *   <li>PENDING_APPROVAL -> SUBMITTED
   *   <li>PENDING_APPROVAL -> CANCELLED
   *   <li>SUBMITTED -> PROCESSING
   *   <li>PROCESSING -> COMPLETED
   *   <li>PROCESSING -> FAILED
   * </ul>
   *
   * @param transactionId the transaction to update
   * @param newStatus the target status
   * @return the updated transaction
   * @throws PaymentException with TRANSACTION_NOT_FOUND if the transaction does not exist
   * @throws PaymentException with INVALID_STATUS_TRANSITION if the transition is not allowed
   */
  public Transaction progressTransaction(UUID transactionId, TransactionStatus newStatus) {
    // TODO: Implement this method
    //
    // 1. Look up the transaction by ID (throw TRANSACTION_NOT_FOUND if missing)
    // 2. Check if the transition from current status to newStatus is valid
    // 3. Update the status and set updatedAt to the current time
    // 4. Save and return the updated transaction

    throw new UnsupportedOperationException("Not implemented yet");
  }
}
