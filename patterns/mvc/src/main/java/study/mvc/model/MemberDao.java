package study.mvc.model;

import java.time.LocalDate;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * MVC에는 데이터 접근을 맡는 별도 요소가 없어서 Model에 둔다.
 * SQL을 이 클래스에 모아 Controller가 MySQL을 모르게 한다.
 */
@Repository
public class MemberDao {

    private static final String FIND_BY_ID =
            "SELECT id, name, email, joined_at FROM member WHERE id = ?";

    private static final RowMapper<Member> MEMBER_MAPPER = (resultSet, rowNumber) -> new Member(
            resultSet.getLong("id"),
            resultSet.getString("name"),
            resultSet.getString("email"),
            resultSet.getObject("joined_at", LocalDate.class));

    private final JdbcTemplate jdbcTemplate;

    public MemberDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Member> findById(long id) {
        // queryForObject는 결과가 없으면 예외를 던지므로, 없는 회원을 Optional로 표현하려고 query를 쓴다.
        return jdbcTemplate.query(FIND_BY_ID, MEMBER_MAPPER, id).stream().findFirst();
    }
}
