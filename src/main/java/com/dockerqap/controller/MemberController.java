package com.dockerqap.controller;

import com.dockerqap.model.Member;
import com.dockerqap.model.MembershipType;
import com.dockerqap.repository.MemberRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberRepository memberRepository;

    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Member createMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @GetMapping("/{id}")
    public Member getMember(@PathVariable Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found"));
    }

    // Search by name
    @GetMapping("/search/by-name")
    public List<Member> searchByName(@RequestParam String name) {
        return memberRepository.findByMemberNameContainingIgnoreCase(name);
    }

    // Search by membership type
    @GetMapping("/search/by-membership-type")
    public List<Member> searchByMembershipType(@RequestParam MembershipType membershipType) {
        return memberRepository.findByMembershipType(membershipType);
    }

    // Search by phone
    @GetMapping("/search/by-phone")
    public List<Member> searchByPhone(@RequestParam String phone) {
        return memberRepository.findByPhoneNumberContaining(phone);
    }

    // Search members by tournament start date
    @GetMapping("/search/by-tournament-start-date")
    public List<Member> searchByTournamentStartDate(
            @RequestParam("startDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        return memberRepository.findByTournamentStartDate(startDate);
    }
}
