CREATE TABLE IF NOT EXISTS users(
    id BIGSERIAL PRIMARY KEY,
    username TEXT UNIQUE,
    password TEXT,
    role TEXT
);

CREATE TABLE IF NOT EXISTS tasks(
    id BIGSERIAL PRIMARY KEY,
    title TEXT,
    description TEXT,
    deadline INTEGER,
    status TEXT,
    user_id BIGINT,
    CONSTRAINT fk_user FOREIGN KEY(user_id) REFERENCES users(id)
);