CREATE TABLE IF NOT EXISTS TEAM
    (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    group_name VARCHAR(10) NOT NULL,
    confederation VARCHAR(50) NOT NULL,
    team_rank INT NOT NULL,
    flag_url VARCHAR(255) NOT NULL
    );
