CREATE DATABASE IF NOT EXISTS db_connect;
USE db_connect;

CREATE TABLE Bus (
    busNo INT PRIMARY KEY,
    ac BOOLEAN,
    capacity INT
);

CREATE TABLE Booking (
    id INT AUTO_INCREMENT PRIMARY KEY,
    passengerName VARCHAR(50),
    busNo INT,
    date DATE,
    FOREIGN KEY (busNo) REFERENCES Bus(busNo)
);

INSERT INTO Bus (busNo, ac, capacity) VALUES (1, true, 2), (2, false, 1), (3, false, 2), (4, true, 1);
