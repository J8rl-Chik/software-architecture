package study.mvc.view;

import study.mvc.model.Member;

/**
 * 출력 형식만 책임진다. 웹 화면으로 바꿀 때 Model은 수정하지 않아도 된다.
 */
public class MemberView {

    public void showMember(Member member) {
        System.out.println("[회원 정보]");
        System.out.println("번호: " + member.id());
        System.out.println("이름: " + member.name());
        System.out.println("이메일: " + member.email());
        System.out.println("가입일: " + member.joinedAt());
    }

    public void showNotFound(long id) {
        System.out.println(id + "번 회원을 찾을 수 없습니다.");
    }

    public void showInvalidId(String input) {
        System.out.println("회원 번호는 숫자여야 합니다. 입력값: " + input);
    }
}
