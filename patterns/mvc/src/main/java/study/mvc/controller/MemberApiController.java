package study.mvc.controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import study.mvc.model.Member;
import study.mvc.model.MemberDao;
import study.mvc.view.MemberJsonView;

/**
 * GET /members/{id} 요청을 처리한다.
 * HTTP 메서드, 경로, 상태 코드는 Controller만 다루고 Model은 HTTP를 모르게 한다.
 */
public class MemberApiController implements HttpHandler {

    public static final String PATH = "/members/";

    private final MemberDao memberDao;
    private final MemberJsonView memberView;

    public MemberApiController(MemberDao memberDao, MemberJsonView memberView) {
        this.memberDao = memberDao;
        this.memberView = memberView;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equals("GET")) {
            exchange.getResponseHeaders().set("Allow", "GET");
            respond(exchange, 405, memberView.renderError("GET 요청만 지원합니다."));
            return;
        }

        long id;
        try {
            id = Long.parseLong(exchange.getRequestURI().getPath().substring(PATH.length()));
        } catch (NumberFormatException e) {
            respond(exchange, 400, memberView.renderError("회원 번호는 숫자여야 합니다."));
            return;
        }

        Optional<Member> member;
        try {
            member = memberDao.findById(id);
        } catch (IllegalStateException e) {
            // 원인은 서버에만 남기고, 클라이언트에는 DB 정보를 노출하지 않는다.
            e.printStackTrace();
            respond(exchange, 500, memberView.renderError("서버 오류가 발생했습니다."));
            return;
        }

        if (member.isPresent()) {
            respond(exchange, 200, memberView.renderMember(member.get()));
        } else {
            respond(exchange, 404, memberView.renderError("회원을 찾을 수 없습니다."));
        }
    }

    private void respond(HttpExchange exchange, int status, String json) throws IOException {
        byte[] body = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        }
    }
}
