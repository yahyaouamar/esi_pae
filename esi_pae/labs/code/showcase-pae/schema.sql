--DROP TABLE IF EXISTS Program;
--DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

/* Creation des tables */

-- CREATE TABLE Course (
--      id      VARCHAR(10) NOT NULL,
--      title   VARCHAR(50) NOT NULL,
--      credits NUMERIC(2)  NOT NULL,
--      CONSTRAINT CoursePK PRIMARY KEY (id)
-- );

CREATE TABLE Student (
     id      IDENTITY,
     name    VARCHAR(20) NOT NULL,
     gender  VARCHAR(8) NOT NULL,
     section VARCHAR(12) NOT NULL
     CONSTRAINT StudentPK PRIMARY KEY (id)
);

-- CREATE TABLE Program (
--      id      int NOT NULL AUTO_INCREMENT,
--      student NUMERIC(10) NOT NULL,
--      course  VARCHAR(10) NOT NULL,
--      CONSTRAINT ProgramPK PRIMARY KEY (id),
--      CONSTRAINT StudentFK FOREIGN KEY (student) REFERENCES Student(id),
--      CONSTRAINT CourseFK  FOREIGN KEY (course)  REFERENCES Course(id)
-- );