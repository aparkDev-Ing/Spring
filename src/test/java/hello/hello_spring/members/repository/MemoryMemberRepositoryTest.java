package hello.hello_spring.members.repository;

import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.impl.MemoryMemberRepository;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class MemoryMemberRepositoryTest {

    //MemberRepository repository = new MemoryMemberRepository();

    MemoryMemberRepository repository = new MemoryMemberRepository();

    @AfterEach
    public void afterEach(){
        //ystem.out.println("Called clearstore");
        repository.clearStore();
    }


    @Test
    public void save(){
        Member member = new Member();
        member.setName("spring");

        repository.save(member);

        Member result = repository.getMemberById(member.getId()).get();

        //System.out.println("result = "+ (result == member));

        //Assertions.assertEquals(member, result);


        Assertions.assertThat(member).isEqualTo(result);

    }

    @Test
    public void findByName(){

        Member member1 = new Member();
        member1.setName("Aaron");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("David");
        repository.save(member2);

        Member member1Result = repository.getMemberByName(member1.getName()).get();
        Member member2Result = repository.getMemberByName(member2.getName()).get();

        Assertions.assertThat(member1).isEqualTo(member1Result);

        Assertions.assertThat(member2).isEqualTo(member2Result);

    }

    @Test
    public void findAll(){

        Member member1 = new Member();
        repository.save(member1);

        Member member2 = new Member();
        repository.save(member2);

        int size = repository.findAll().size();
        Assertions.assertThat(size).isEqualTo(2);
    }

}
