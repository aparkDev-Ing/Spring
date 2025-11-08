package hello.hello_spring.members.service;

import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional
//@Service
public class MemberService {


    private MemberRepository memberRepository;

    @Autowired
    public MemberService(MemberRepository memberRepository){
        this.memberRepository=memberRepository;
    }

    public Long join(Member member){

       validateDuplicate(member);
       memberRepository.save(member);

       return member.getId();
    }

    public List<Member> findAllMembers(){

        return memberRepository.findAll();
    }

    public Optional<Member> findMemberByName(String name){
        return memberRepository.getMemberByName(name);
    }
    public Optional<Member> findMemberById(Long memberId){
        return memberRepository.getMemberById(memberId);
    }

    public void validateDuplicate(Member member){
        memberRepository.getMemberByName(member.getName()).ifPresent(m -> {
            throw new IllegalStateException("Member is already added in system! "+ m);
        });

    }

}
