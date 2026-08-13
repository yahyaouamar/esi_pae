INSERT INTO User (username,password,enabled) values ('mcd','{bcrypt}$2a$10$YqviTSsx3..moyikdVrhm.tr8woUqFBqf4egwuMRGj/qVkqFlNyp6',true);
INSERT INTO Authority (id,username,authority) values (1,'mcd','PROF');
INSERT INTO User (username,password,enabled) values ('40001','{noop}40001',true);
INSERT INTO Authority (id,username,authority) values (2,'40001','STUDENT');
