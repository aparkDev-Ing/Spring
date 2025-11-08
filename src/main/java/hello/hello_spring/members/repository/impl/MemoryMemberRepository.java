package hello.hello_spring.members.repository.impl;

import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.repository.MemberRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

//@Repository
public class MemoryMemberRepository implements MemberRepository {

    //should use thread safe object
    public static Map<Long, Member> store = new HashMap<>();
    //static 으로함으로써, 모든 테스트 메소드가 같은 객체를 공유하게되고 그 resource 관리에대한 예제


    AtomicLong sequence = new AtomicLong(0l);
    public Member save(Member member){
        member.setId(sequence.incrementAndGet());
        store.put(member.getId(),member);

        return member;
    };

    public Optional<Member> getMemberById(Long id){

        return Optional.ofNullable(store.get(id));
    };

    public Optional<Member> getMemberByName(String name){

        return store.values().stream().filter(member -> member.getName().equals(name)).findAny();
    };

    public List<Member> findAll(){
        return new ArrayList<>(store.values());
    };

    public void clearStore(){
        store.clear();
    }

}
