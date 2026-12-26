package study.mvc.model;

import java.time.LocalDate;

public record Member(long id, String name, String email, LocalDate joinedAt) {
}
