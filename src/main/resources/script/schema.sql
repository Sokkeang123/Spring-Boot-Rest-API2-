
CREATE TABLE IF NOT EXISTS app_users(
    user_id SERIAL PRIMARY KEY ,
    username VARCHAR(20) UNIQUE  NOT NULL ,
    email VARCHAR(20) UNIQUE  NOT NULL ,
    password TEXT  NOT NULL ,
    full_name VARCHAR(20)
);