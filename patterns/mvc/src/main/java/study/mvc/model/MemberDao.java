package study.mvc.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

/**
 * MVC에는 데이터 접근을 맡는 별도 요소가 없어서 Model에 둔다.
 * SQL을 이 클래스에 모아 Controller와 View가 MySQL을 모르게 한다.
 */
public class MemberDao {

    private static final String FIND_BY_ID =
            "SELECT id, name, email, joined_at FROM member WHERE id = ?";

    private final String url;
    private final String user;
    private final String password;

    public MemberDao(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public Optional<Member> findById(long id) {
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID)) {
            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? Optional.of(toMember(resultSet)) : Optional.empty();
            }
        } catch (SQLException e) {
            // SQLException을 그대로 던지면 Controller가 JDBC에 의존하게 된다.
            throw new IllegalStateException("회원 조회에 실패했습니다. id=" + id, e);
        }
    }

    private Member toMember(ResultSet resultSet) throws SQLException {
        return new Member(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("email"),
                resultSet.getObject("joined_at", LocalDate.class));
    }
}
