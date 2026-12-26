package study.mvc.controller;

import study.mvc.model.MemberDao;
import study.mvc.view.MemberView;

/**
 * 입력을 해석해 Model을 호출하고, 결과에 맞는 View를 고른다.
 * SQL과 출력 형식은 각각 Model과 View에 맡긴다.
 */
public class MemberController {

    private final MemberDao memberDao;
    private final MemberView memberView;

    public MemberController(MemberDao memberDao, MemberView memberView) {
        this.memberDao = memberDao;
        this.memberView = memberView;
    }

    public void findMember(String input) {
        long id;
        try {
            id = Long.parseLong(input.trim());
        } catch (NumberFormatException e) {
            memberView.showInvalidId(input);
            return;
        }

        memberDao.findById(id).ifPresentOrElse(
                memberView::showMember,
                () -> memberView.showNotFound(id));
    }
}
