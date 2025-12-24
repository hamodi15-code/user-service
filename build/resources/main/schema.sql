DROP TABLE IF EXISTS users;

CREATE TABLE users (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      first_name VARCHAR(100) NOT NULL DEFAULT '',
                      last_name VARCHAR(100) NOT NULL DEFAULT '',
                      email VARCHAR(100) NOT NULL DEFAULT '',
                      age INTEGER,
                      address VARCHAR(100) NOT NULL DEFAULT '',
                      join_date DATE
);



