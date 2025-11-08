package hello.hello_spring.members.service;

import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.MemberRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
public class MemberServiceIntegrationTest {

    @Autowired
    MemberService memberService;

    @Autowired
    MemberRepository memberRepository;


    @Test
    void join() {
        //given
        Member member = new Member("David");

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



}

