package com.turkcell.libary_management_ddd.infrastructure.persistence.repository;

import com.turkcell.libary_management_ddd.domain.model.BookId;
import com.turkcell.libary_management_ddd.domain.model.Loan;
import com.turkcell.libary_management_ddd.domain.model.LoanId;
import com.turkcell.libary_management_ddd.domain.model.LoanStatus;
import com.turkcell.libary_management_ddd.domain.model.MemberId;
import com.turkcell.libary_management_ddd.domain.repository.LoanRepository;
import com.turkcell.libary_management_ddd.infrastructure.persistence.entity.LoanEntity;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of LoanRepository
 * Adapter that converts between domain objects and JPA entities
 */
@Repository
public class LoanRepositoryImpl implements LoanRepository {
    
    private final LoanJpaRepository jpaRepository;
    
    public LoanRepositoryImpl(LoanJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public Loan save(Loan loan) {
        LoanEntity entity = convertToEntity(loan);
        LoanEntity savedEntity = jpaRepository.save(entity);
        return convertToDomain(savedEntity);
    }
    
    @Override
    public Optional<Loan> findById(LoanId loanId) {
        return jpaRepository.findByLoanId(loanId.getValue())
                .map(this::convertToDomain);
    }
    
    @Override
    public List<Loan> findByMemberId(MemberId memberId) {
        List<LoanEntity> entities = jpaRepository.findByMemberId(memberId.getValue());
        return entities.stream()
                .map(this::convertToDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Loan> findActiveByMemberId(MemberId memberId) {
        List<LoanEntity> entities = jpaRepository.findByMemberIdAndStatus(
            memberId.getValue(), 
            LoanStatus.ACTIVE.name()
        );
        return entities.stream()
                .map(this::convertToDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Loan> findAll() {
        List<LoanEntity> entities = jpaRepository.findAll();
        return entities.stream()
                .map(this::convertToDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void delete(LoanId loanId) {
        jpaRepository.findByLoanId(loanId.getValue())
                .ifPresent(jpaRepository::delete);
    }
    
    /**
     * Convert domain Loan to JPA Entity
     */
    private LoanEntity convertToEntity(Loan loan) {
        return new LoanEntity(
            loan.getId().getValue(),
            loan.getBookId().getValue(),
            loan.getMemberId().getValue(),
            loan.getRequestDate(),
            loan.getDueDate(),
            loan.getReturnDate(),
            loan.getStatus().name(),
            loan.getExtensionCount()
        );
    }
    
    /**
     * Convert JPA Entity to domain Loan
     */
    private Loan convertToDomain(LoanEntity entity) {
        return new Loan(
            LoanId.of(entity.getLoanId()),
            BookId.of(entity.getBookId()),
            MemberId.of(entity.getMemberId()),
            entity.getRequestDate(),
            entity.getDueDate(),
            entity.getReturnDate(),
            LoanStatus.valueOf(entity.getStatus()),
            entity.getExtensionCount() != null ? entity.getExtensionCount() : 0
        );
    }
}
