package study.mvc;

import java.util.Scanner;
import study.mvc.controller.MemberController;
import study.mvc.model.MemberDao;
import study.mvc.view.MemberView;

/**
 * 객체 조립을 한곳에 모아, 각 클래스가 협력 객체의 생성 방법을 모르게 한다.
 */
public class Main {

    public static void main(String[] args) {
        MemberDao memberDao = new MemberDao(
                "jdbc:mysql://localhost:3306/study",
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD"));
        MemberController controller = new MemberController(memberDao, new MemberView());

        System.out.print("조회할 회원 번호: ");
        controller.findMember(new Scanner(System.in).nextLine());
    }
}
