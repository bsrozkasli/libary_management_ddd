package com.turkcell.libary_management_ddd.infrastructure.config;

import com.turkcell.libary_management_ddd.domain.model.Member;
import com.turkcell.libary_management_ddd.domain.model.MemberId;
import com.turkcell.libary_management_ddd.domain.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class DataInitializer implements CommandLineRunner {
    
    private final MemberRepository memberRepository;
    
    public DataInitializer(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Create sample members
        Member member1 = new Member(
            MemberId.of("member-1"),
            "test",
            "test",
            "test@example.com"
        );
        
        Member member2 = new Member(
            MemberId.of("member-2"),
            "test1",
            "test1",
            "test1@example.com"
        );
        
        Member member3 = new Member(
            MemberId.of("member-3"),
            "test3",
            "test3",
            "test3@example.com"
        );
        
        // Save members
        memberRepository.save(member1);
        memberRepository.save(member2);
        memberRepository.save(member3);
        
        System.out.println("Sample data initialized successfully!");
    }
}
