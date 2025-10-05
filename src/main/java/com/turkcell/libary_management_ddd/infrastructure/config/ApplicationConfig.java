package com.turkcell.libary_management_ddd.infrastructure.config;

import com.turkcell.libary_management_ddd.domain.repository.LoanRepository;
import com.turkcell.libary_management_ddd.domain.repository.MemberRepository;
import com.turkcell.libary_management_ddd.domain.service.LoanDomainService;
import com.turkcell.libary_management_ddd.infrastructure.persistence.repository.LoanRepositoryImpl;
import com.turkcell.libary_management_ddd.infrastructure.persistence.repository.MemberRepositoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ApplicationConfig {
    
    @Bean
    public LoanDomainService loanDomainService(LoanRepository loanRepository, MemberRepository memberRepository) {
        return new LoanDomainService(loanRepository, memberRepository);
    }
}
