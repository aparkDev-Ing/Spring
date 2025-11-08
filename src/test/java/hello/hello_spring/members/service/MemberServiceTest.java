package hello.hello_spring.members.service;

import hello.hello_spring.members.domain.Member;

import hello.hello_spring.members.repository.impl.JdbcMemberRepository;
import hello.hello_spring.members.repository.impl.MemoryMemberRepository;
import hello.hello_spring.members.service.MemberService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.assertj.core.api.Assertions;


import javax.sql.DataSource;

import static org.assertj.core.api.Fail.fail;

class MemberServiceTest {


    MemberService memberService ;
    MemoryMemberRepository memberRepository;

    @BeforeEach
    public void beforeEach(){

        memberRepository = new MemoryMemberRepository();
        memberService = new MemberService(memberRepository);
    }
    @AfterEach
    public void afterEach(){
        //ystem.out.println("Called clearstore");
        memberRepository.clearStore();
    }

    @Test
    void join() {
        //given
        Member member = new Member("Aaron");

        //when
        Long saveId = memberService.join(member);

        //then
        Long expectedId = memberService.findMemberById(saveId).get().getId();
        Assertions.assertThat(saveId).isEqualTo(expectedId);
    }

    @Test
    void validateDuplicateExceptions() {
        //given
        Member member1 = new Member("Aaron");
        Member member2 = new Member("Aaron");

        //when
        memberService.join(member1);
        IllegalStateException e = org.junit.jupiter.api.Assertions.assertThrows(IllegalStateException.class, () -> memberService.join(member2));
        //Assertions.assertThat(e.getMessage()).isEqualTo("Member is already added in system! ");

//        try {
//            memberService.join(member2);
//            fail();
//        }
//        catch(IllegalStateException e){
//            Assertions.assertThat(e.getMessage().equals("Member is already added in system! "));
//        }


        //memberService.join(member2);

    }

    @Test
    void findAllMembers() {
    }

    @Test
    void findMemberById() {
    }
}