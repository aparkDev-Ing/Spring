package hello.hello_spring.members.config;

import hello.hello_spring.aop.TimeTraceAop;
import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.MemberRepository;
import hello.hello_spring.members.repository.impl.JdbcMemberRepository;
import hello.hello_spring.members.repository.impl.JdbcTemplateMemberRepository;
import hello.hello_spring.members.repository.impl.JpaMemberRepository;
import hello.hello_spring.members.repository.impl.MemoryMemberRepository;
import hello.hello_spring.members.service.MemberService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import javax.xml.crypto.Data;

@Configuration
public class SpringConfig {

//    DataSource dataSource;
//    EntityManager em;

    private final MemberRepository memberRepository;

//    @Autowired
//    public SpringConfig(DataSource dataSource){
//        this.dataSource=dataSource;
//    }
    //    @Autowired
//    public SpringConfig(EntityManager em){
//        this.em=em;
//    }

    @Autowired
    public SpringConfig(MemberRepository memberRepository){
        this.memberRepository=memberRepository;
    }

//    @Bean
//    public MemberService memberService(){
//        return new MemberService(memberRepository());
//    }

    @Bean
    public MemberService memberService(){
        return new MemberService(memberRepository);
    }

    @Bean
    public TimeTraceAop timeTraceAop(){
        return new TimeTraceAop();
    }

//    @Bean
//    public MemberRepository memberRepository(){
////        return new MemoryMemberRepository();
//        //return new JdbcMemberRepository(dataSource);
//        //return new JdbcTemplateMemberRepository(dataSource);
//        //return new JpaMemberRepository(em);
//
//    }

}
