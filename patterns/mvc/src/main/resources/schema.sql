CREATE TABLE member (
    id        BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(50)  NOT NULL,
    email     VARCHAR(100) NOT NULL UNIQUE,
    joined_at DATE         NOT NULL
);

INSERT INTO member (name, email, joined_at) VALUES
    ('김하나', 'hana@example.com', '2026-01-15'),
    ('이두리', 'duri@example.com', '2026-03-02');
