package com.turkcell.libary_management_ddd.infrastructure.persistence.repository;

import com.turkcell.libary_management_ddd.domain.model.Member;
import com.turkcell.libary_management_ddd.domain.model.MemberId;
import com.turkcell.libary_management_ddd.domain.model.MemberStatus;
import com.turkcell.libary_management_ddd.domain.repository.MemberRepository;
import com.turkcell.libary_management_ddd.infrastructure.persistence.entity.MemberEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of MemberRepository
 * Adapter that converts between domain objects and JPA entities
 */
@Repository
public class MemberRepositoryImpl implements MemberRepository {
    
    private final MemberJpaRepository jpaRepository;
    
    public MemberRepositoryImpl(MemberJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public Member save(Member member) {
        MemberEntity entity = convertToEntity(member);
        MemberEntity savedEntity = jpaRepository.save(entity);
        return convertToDomain(savedEntity);
    }
    
    @Override
    public Optional<Member> findById(MemberId memberId) {
        return jpaRepository.findByMemberId(memberId.getValue())
                .map(this::convertToDomain);
    }
    
    @Override
    public Optional<Member> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(this::convertToDomain);
    }
    
    @Override
    public List<Member> findAll() {
        List<MemberEntity> entities = jpaRepository.findAll();
        return entities.stream()
                .map(this::convertToDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Member> findActiveMembers() {
        List<MemberEntity> entities = jpaRepository.findByStatus(MemberStatus.ACTIVE.name());
        return entities.stream()
                .map(this::convertToDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void delete(MemberId memberId) {
        jpaRepository.findByMemberId(memberId.getValue())
                .ifPresent(jpaRepository::delete);
    }
    
    /**
     * Convert domain Member to JPA Entity
     */
    private MemberEntity convertToEntity(Member member) {
        return new MemberEntity(
            member.getId().getValue(),
            member.getFirstName(),
            member.getLastName(),
            member.getEmail(),
            member.getStatus().name()
        );
    }
    
    /**
     * Convert JPA Entity to domain Member
     */
    private Member convertToDomain(MemberEntity entity) {
        return new Member(
            MemberId.of(entity.getMemberId()),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail()
        );
    }
}
