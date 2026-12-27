package study.mvc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import study.mvc.model.Member;
import study.mvc.model.MemberDao;

/**
 * HTTP 경로와 상태 코드는 Controller만 다루고 Model은 HTTP를 모르게 한다.
 * View에 해당하는 JSON 변환은 Spring이 Jackson으로 처리하므로 별도 클래스가 없다.
 */
@RestController
public class MemberApiController {

    private final MemberDao memberDao;

    public MemberApiController(MemberDao memberDao) {
        this.memberDao = memberDao;
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<Member> findMember(@PathVariable long id) {
        return ResponseEntity.of(memberDao.findById(id));
    }
}
