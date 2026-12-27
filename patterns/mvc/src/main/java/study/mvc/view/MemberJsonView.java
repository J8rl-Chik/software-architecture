package study.mvc.view;

import study.mvc.model.Member;

/**
 * REST API에서는 JSON 응답 본문이 View다.
 * 콘솔용 MemberView와 같은 Member를 받아 표현만 다르게 한다.
 */
public class MemberJsonView {

    public String renderMember(Member member) {
        return """
                {"id": %d, "name": "%s", "email": "%s", "joinedAt": "%s"}"""
                .formatted(
                        member.id(),
                        escape(member.name()),
                        escape(member.email()),
                        member.joinedAt());
    }

    public String renderError(String message) {
        return """
                {"message": "%s"}""".formatted(escape(message));
    }

    // 외부 라이브러리 없이 예제를 유지하려고 직접 처리한다. 실무에서는 Jackson 등을 쓴다.
    private String escape(String value) {
        StringBuilder escaped = new StringBuilder();
        for (char c : value.toCharArray()) {
            if (c == '"' || c == '\\') {
                escaped.append('\\').append(c);
            } else if (c < 0x20) {
                escaped.append(String.format("\\u%04x", (int) c));
            } else {
                escaped.append(c);
            }
        }
        return escaped.toString();
    }
}
