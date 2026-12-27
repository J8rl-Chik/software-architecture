package study.mvc;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import study.mvc.controller.MemberApiController;
import study.mvc.model.MemberDao;
import study.mvc.view.MemberJsonView;

/**
 * REST API용 시작점. 콘솔용 Main과 같은 Model을 쓰고 Controller와 View만 바꿔 조립한다.
 */
public class ApiMain {

    public static void main(String[] args) throws IOException {
        MemberDao memberDao = new MemberDao(
                "jdbc:mysql://localhost:3306/study",
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD"));
        MemberApiController controller = new MemberApiController(memberDao, new MemberJsonView());

        // 인증이 없는 예제이므로 이 PC에서만 접속할 수 있게 한다.
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);
        server.createContext(MemberApiController.PATH, controller);
        server.start();
        System.out.println("http://localhost:8080/members/1");
    }
}
