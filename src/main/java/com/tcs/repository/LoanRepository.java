package com.tcs.repository;

import com.tcs.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    // Find all loans for a given applicant name that have PENDING status
    List<Loan> findByApplicantNameAndStatus(String applicantName, String status);
}