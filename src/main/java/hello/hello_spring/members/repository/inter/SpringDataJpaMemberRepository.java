package hello.hello_spring.members.repository.inter;

import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.MemberRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//, MemberRepository
public interface SpringDataJpaMemberRepository extends JpaRepository<Member,Long>, MemberRepository {

    Optional<Member> findByName(String name);
}

