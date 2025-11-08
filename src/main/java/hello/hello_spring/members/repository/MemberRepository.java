package hello.hello_spring.members.repository;

import hello.hello_spring.members.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    public Member save(Member member);

    public Optional<Member> getMemberById(Long id);

    public Optional<Member> getMemberByName(String name);

    public List<Member> findAll();


}
