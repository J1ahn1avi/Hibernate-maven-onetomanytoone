
CREATE database emp_dep_db;
use emp_dep_db;
CREATE TABLE emp(
    eid INT AUTO_INCREMENT PRIMARY KEY,
    ename VARCHAR(50),
    sal DOUBLE(10,2),
    desig VARCHAR(30),
    deptno INT,
    FOREIGN KEY (deptno) REFERENCES dept(deptno) ON DELETE CASCADE
);

CREATE TABLE dept(
    deptno INT AUTO_INCREMENT PRIMARY KEY,
    deptname VARCHAR(30),
    loc VARCHAR(50)
);


