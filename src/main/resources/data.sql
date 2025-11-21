INSERT INTO roles(name) VALUES ('USER');
INSERT INTO roles(name) VALUES ('ADMIN');

INSERT INTO users(username, password, role_id)
VALUES ('admin', 'easy', (SELECT id FROM roles WHERE name = 'ADMIN'));
