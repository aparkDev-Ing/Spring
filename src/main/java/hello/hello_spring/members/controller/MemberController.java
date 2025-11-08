package hello.hello_spring.members.controller;

import org.springframework.ui.Model;
import hello.hello_spring.members.domain.Member;
import hello.hello_spring.members.dto.MemberForm;
import hello.hello_spring.members.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberController {

    MemberService memberService;

    @Autowired
    public MemberController(MemberService memberService){
        this.memberService=memberService;
    }

    @GetMapping("members/new")
    public String createForm(){

        return "members/createMemberForm";
    }

    @PostMapping("members/new/save")
    public String create(MemberForm form){

        Member member = new Member(form.getName());
        memberService.join(member);

        //System.out.println(memberService.findMemberById(member.getId()).get());

        return"redirect:/";
    }

    @GetMapping("members/oneMember")
    public String getMember(@RequestParam(required = true, value="name") String name,  Model model){

        String memberName = memberService.findMemberByName(name).orElseGet(()->new Member()).getName();

        System.out.println(memberName);

        model.addAttribute("memberName", memberName);

        return "members/member";
    }
    @GetMapping("members/all")
    public String getAllMembers(Model model){

        model.addAttribute("members", memberService.findAllMembers());

        return "members/memberList";
    }


}
