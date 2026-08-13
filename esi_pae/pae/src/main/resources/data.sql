INSERT INTO Course (id, label, ects) VALUES ('INT1', 'Introductions', 10);
INSERT INTO Course (id, label, ects) VALUES ('MAT1', 'Mathématiques II', 3);
INSERT INTO Course (id, label, ects) VALUES ('CAI1', 'Anglais I', 2);
INSERT INTO Course (id, label, ects) VALUES ('DEV1', 'Développement I', 10);
INSERT INTO Course (id, label, ects) VALUES ('DEV2', 'Développement II', 10);
INSERT INTO Course (id, label, ects) VALUES ('WEBG2', 'Développement web I', 5);

INSERT INTO Student (matricule, nom, genre, section) VALUES ('6', 'Dracaufeu', 0, 0);
INSERT INTO Student (matricule, nom, genre, section) VALUES ('19', 'Ratata', 0, 0);
INSERT INTO Student (matricule, nom, genre, section) VALUES ('25', 'Pikachu', 1, 0);
INSERT INTO Student (matricule, nom, genre, section) VALUES ('39', 'Roudoudou', 1, 1);
INSERT INTO Student (matricule, nom, genre, section) VALUES ('309', 'Dynavolt', 0, 1);
INSERT INTO Student (matricule, nom, genre, section) VALUES ('378', 'Regice', 0, 2);
INSERT INTO Student (matricule, nom, genre, section) VALUES ('391', 'fddfds', 1, 1);

INSERT INTO STUDENT_COURSE (student_matricule, course_id) VALUES ('6', 'INT1');

INSERT INTO User (username, password, enabled) VALUES ('jlc', '{bcrypt}$2a$10$yrJq5uSJVH6Jej504Wrqqel78maYfnmbp47UgDcmNNuGZ/pOJMp8q', true);
INSERT INTO User (username, password, enabled) VALUES ('intruder', '{bcrypt}$2a$10$cS9pLNwgRjne7pZPyTOwWOEVct9FfQjSl9WkwNdZ/7eWQ0jOb7qPa', true);
INSERT INTO User (username, password, enabled) VALUES ('tgb', '{bcrypt}$2a$10$Jq8bmKw963SOcogJ/H7A.OYt45z99HGBO7WergOFwEK9/tsDyHyr2', true);

INSERT INTO Authority (id, username, authority) VALUES (1, 'jlc', 'ENSEIGNANT');
INSERT INTO Authority (id, username, authority) VALUES (2, 'intruder', 'ÉTUDIANT');
INSERT INTO Authority (id, username, authority) VALUES (3, 'tgb', 'SECRÉTARIAT');