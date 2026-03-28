package com.tcs.service;

import com.tcs.entity.Loan;
import com.tcs.exception.DuplicateLoanApplicationException;
import com.tcs.exception.InvalidLoanAmountException;
import com.tcs.exception.LoanNotFoundException;
import com.tcs.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private LoanRepository loanRepository;

  
    @Override
    public Loan createLoan(Loan loan) {

        // Business Rule 1 & 2: Validate loan amount
        if (loan.getLoanAmount() <= 0 || loan.getLoanAmount() > 5_000_000) {
            throw new InvalidLoanAmountException(
                "Loan amount must be between 1 and 5000000"
            );
        }

        // Business Rule 3: Reject if applicant already has a PENDING loan
        List<Loan> pendingLoans = loanRepository
            .findByApplicantNameAndStatus(loan.getApplicantName(), "PENDING");

        if (!pendingLoans.isEmpty()) {
            throw new DuplicateLoanApplicationException(
                "Applicant already has a loan application with PENDING status"
            );
        }

        // Default status is PENDING for new applications
        loan.setStatus("PENDING");
        return loanRepository.save(loan);
    }

    // ── GET ALL LOANS ─────────────────────────────────────────────────────────
    @Override
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // ── GET LOAN BY ID ────────────────────────────────────────────────────────
    @Override
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
            .orElseThrow(() -> new LoanNotFoundException(
                "Loan not found with ID: " + id
            ));
    }

    // ── UPDATE LOAN STATUS ────────────────────────────────────────────────────
    @Override
    public Loan updateLoanStatus(Long id, String status) {
        Loan existingLoan = loanRepository.findById(id)
            .orElseThrow(() -> new LoanNotFoundException(
                "Loan not found with ID: " + id
            ));

        existingLoan.setStatus(status);
        return loanRepository.save(existingLoan);
    }
}