CREATE DATABASE IF NOT EXISTS `employee_directory`;
USE `employee-directory`;

DROP TABLE IF EXISTS `employee`;

CREATE TABLE `employee`(
    `id` int NOT NULL AUTO_INCREMENT,
    `first_name` VARCHAR(20) DEFAULT NULL,
    `last_name` VARCHAR(30) DEFAULT NULL,
    `email` VARCHAR(45) DEFAULT NULL,
    PRIMARY KEY(`id`)
    )ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;

INSERT INTO `employee` VALUES
	(1,'Harry','Styles','Harry@gmail.com'),
	(2,'Emma','Watson','Emma@gmail.com'),
	(3,'Sansa','Stark','Sansa@gmail.com'),
	(4,'Frodo','Baggins','Frodo@gmail.com'),
	(5,'Emilia','Clarke','Emilia@gmail.com');

