package hello.hello_spring.members.repository.impl;

import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.MemberRepository;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class JpaMemberRepository implements MemberRepository {

    public EntityManager em;

    @Autowired
    public JpaMemberRepository(EntityManager em){
        this.em=em;
    }

    @Override
    public Member save(Member member) {
        em.persist(member);
        return member;
    }

    @Override
    public Optional<Member> getMemberById(Long id) {

        return Optional.ofNullable(em.find(Member.class,id));
    }

    @Override
    public Optional<Member> getMemberByName(String name) {

        return em.createQuery("select m from Member m where m.name= :name",Member.class).setParameter("name",name).getResultList().stream().findAny();
    }

    @Override
    public List<Member> findAll() {

        return em.createQuery("select m from Member m where m.name= :name)",Member.class).getResultList();
    }
}
