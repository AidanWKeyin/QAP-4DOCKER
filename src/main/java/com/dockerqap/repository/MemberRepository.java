package com.dockerqap.repository;

import com.dockerqap.model.Member;
import com.dockerqap.model.MembershipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByNameContainingIgnoreCase(String name);

    List<Member> findByMembershipType(MembershipType membershipType);

    List<Member> findByPhoneNumberContaining(String phoneNumber);

    @Query("select distinct m from Member m join m.tournaments t where t.startDate = :startDate")
    List<Member> findByTournamentStartDate(LocalDate startDate);
}
