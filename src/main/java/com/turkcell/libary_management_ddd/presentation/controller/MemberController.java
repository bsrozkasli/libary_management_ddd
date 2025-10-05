package com.turkcell.libary_management_ddd.presentation.controller;

import com.turkcell.libary_management_ddd.application.dto.MemberDto;
import com.turkcell.libary_management_ddd.domain.model.Member;
import com.turkcell.libary_management_ddd.domain.model.MemberId;
import com.turkcell.libary_management_ddd.domain.repository.MemberRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "*")
public class MemberController {
    
    private final MemberRepository memberRepository;
    
    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
    
    /**
     * Get all members
     */
    @GetMapping
    public ResponseEntity<List<MemberDto>> getAllMembers() {
        List<Member> members = memberRepository.findAll();
        List<MemberDto> memberDtos = members.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(memberDtos);
    }
    
    /**
     * Get member by ID
     */
    @GetMapping("/{memberId}")
    public ResponseEntity<MemberDto> getMemberById(@PathVariable String memberId) {
        MemberId id = MemberId.of(memberId);
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        return ResponseEntity.ok(convertToDto(member));
    }
    
    /**
     * Get active members
     */
    @GetMapping("/active")
    public ResponseEntity<List<MemberDto>> getActiveMembers() {
        List<Member> members = memberRepository.findActiveMembers();
        List<MemberDto> memberDtos = members.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(memberDtos);
    }
    
    /**
     * Convert Member domain object to MemberDto
     */
    private MemberDto convertToDto(Member member) {
        return new MemberDto(
            member.getId().getValue(),
            member.getFirstName(),
            member.getLastName(),
            member.getEmail(),
            member.getStatus().name()
        );
    }
}
