INSERT INTO users (username, password, nickname, timezone, role) VALUES
('alice', '$2a$10$7EqJtq98hPqEX7fNZaFWoO4eYdGQw8sELpAo0P5NdVs4KJIp4jOS6', 'Alice', 'UTC-5', 'ADMIN'),
('bob', '$2a$10$7EqJtq98hPqEX7fNZaFWoO4eYdGQw8sELpAo0P5NdVs4KJIp4jOS6', 'Bob', 'UTC+1', 'USER'),
('carol', '$2a$10$7EqJtq98hPqEX7fNZaFWoO4eYdGQw8sELpAo0P5NdVs4KJIp4jOS6', 'Carol', 'UTC+8', 'USER'),
('dave', '$2a$10$7EqJtq98hPqEX7fNZaFWoO4eYdGQw8sELpAo0P5NdVs4KJIp4jOS6', 'Dave', 'UTC+0', 'USER'),
('erin', '$2a$10$7EqJtq98hPqEX7fNZaFWoO4eYdGQw8sELpAo0P5NdVs4KJIp4jOS6', 'Erin', 'UTC-8', 'USER');

INSERT INTO skills (name, category) VALUES
('Java', 'Programming'),
('Spring Boot', 'Programming'),
('Vue.js', 'Frontend'),
('PostgreSQL', 'Database'),
('Redis', 'Database'),
('Data Analysis', 'Analytics');

INSERT INTO user_skills (user_id, skill_id, type, level) VALUES
(1, 1, 'teach', 4),
(1, 3, 'learn', 3),
(2, 3, 'teach', 4),
(2, 4, 'learn', 2),
(3, 4, 'teach', 5),
(3, 1, 'learn', 3),
(4, 2, 'teach', 4),
(4, 5, 'learn', 2),
(5, 6, 'teach', 3),
(5, 2, 'learn', 2);