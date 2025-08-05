/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 9.0.1 : Database - 133springdb
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`133springdb` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `133springdb`;

/*Table structure for table `address_tbl` */

DROP TABLE IF EXISTS `address_tbl`;

CREATE TABLE `address_tbl` (
  `id` int NOT NULL AUTO_INCREMENT,
  `city` varchar(255) DEFAULT NULL,
  `country` varchar(255) DEFAULT NULL,
  `state` varchar(255) DEFAULT NULL,
  `zipcode` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `address_tbl` */

insert  into `address_tbl`(`id`,`city`,`country`,`state`,`zipcode`) values 
(1,NULL,NULL,NULL,NULL),
(2,NULL,NULL,NULL,NULL),
(3,NULL,NULL,NULL,NULL),
(4,NULL,NULL,NULL,NULL),
(5,NULL,NULL,NULL,NULL),
(6,NULL,NULL,NULL,NULL);

/*Table structure for table `department_table` */

DROP TABLE IF EXISTS `department_table`;

CREATE TABLE `department_table` (
  `id` int NOT NULL AUTO_INCREMENT,
  `dept_head` varchar(255) DEFAULT NULL,
  `dept_name` varchar(255) DEFAULT NULL,
  `dept_phone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `department_table` */

insert  into `department_table`(`id`,`dept_head`,`dept_name`,`dept_phone`) values 
(5,'Pragya Poudel','Engineer','9841986547'),
(6,'Sameer Kumar','Marketing','8888'),
(7,'prahari','Nurse','99999');

/*Table structure for table `department_tbl` */

DROP TABLE IF EXISTS `department_tbl`;

CREATE TABLE `department_tbl` (
  `id` int NOT NULL,
  `dept_head` varchar(255) DEFAULT NULL,
  `dept_name` varchar(255) DEFAULT NULL,
  `dept_phone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `department_tbl` */

/*Table structure for table `department_tbl_seq` */

DROP TABLE IF EXISTS `department_tbl_seq`;

CREATE TABLE `department_tbl_seq` (
  `next_val` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `department_tbl_seq` */

insert  into `department_tbl_seq`(`next_val`) values 
(1);

/*Table structure for table `department_tblee` */

DROP TABLE IF EXISTS `department_tblee`;

CREATE TABLE `department_tblee` (
  `id` int NOT NULL,
  `dept_head` varchar(255) DEFAULT NULL,
  `dept_name` varchar(255) DEFAULT NULL,
  `dept_phone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `department_tblee` */

/*Table structure for table `employee_projects` */

DROP TABLE IF EXISTS `employee_projects`;

CREATE TABLE `employee_projects` (
  `employee_id` bigint NOT NULL,
  `projects` varchar(255) DEFAULT NULL,
  KEY `FKloxncpqrjelkyyqmc4f6p3ku5` (`employee_id`),
  CONSTRAINT `FKloxncpqrjelkyyqmc4f6p3ku5` FOREIGN KEY (`employee_id`) REFERENCES `employee_tbl` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `employee_projects` */

insert  into `employee_projects`(`employee_id`,`projects`) values 
(2,'project-2'),
(3,'project-1'),
(3,'project-2'),
(3,'project-3'),
(3,'project-4'),
(3,'project-5'),
(1,'project-2'),
(4,'project-2'),
(5,'project-2');

/*Table structure for table `employee_tbl` */

DROP TABLE IF EXISTS `employee_tbl`;

CREATE TABLE `employee_tbl` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `company_name` varchar(255) DEFAULT NULL,
  `dob` date DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `fname` varchar(255) DEFAULT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `join_date` date DEFAULT NULL,
  `lname` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `post` varchar(255) DEFAULT NULL,
  `salary` int NOT NULL,
  `address_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK3jvqbl8c5ti8u53b14vxd1av0` (`address_id`),
  CONSTRAINT `FKi99fqjcgrkrb1t3w12pn82n39` FOREIGN KEY (`address_id`) REFERENCES `address_tbl` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `employee_tbl` */

insert  into `employee_tbl`(`id`,`company_name`,`dob`,`email`,`fname`,`gender`,`join_date`,`lname`,`phone`,`post`,`salary`,`address_id`) values 
(1,'Nankai','1992-12-06','pragyapoudel77@gmail.com','Pragya','female','1222-12-12','Poudel','17822051232','Student',3000,4),
(2,'Nankai','2025-02-06','pragyapoudel77@gmail.com','k','female','2025-01-30','k','17822051232','Student',2222,2),
(3,'Google','2025-02-05','pragyapoudel77@gmail.com','Pragya','female','2025-02-20','Poudel','17822051232','Engineer',200000000,3),
(4,'Nankai','2025-02-06','pragyapoudel77@gmail.com','krishna','male','2025-01-30','thapa','17822051232','Student',2222,5),
(5,'Nankai','2025-02-06','pragyapoudel77@gmail.com','krishna','male','2025-01-30','thapa','17822051232','Student',2222,6);

/*Table structure for table `employee_tbl_departments` */

DROP TABLE IF EXISTS `employee_tbl_departments`;

CREATE TABLE `employee_tbl_departments` (
  `employee_id` bigint NOT NULL,
  `departments_id` int NOT NULL,
  KEY `FKo9bhcs33mh73m38jpt0bpp92j` (`departments_id`),
  KEY `FKskgae846cjxknxwf84akm982r` (`employee_id`),
  CONSTRAINT `FKo9bhcs33mh73m38jpt0bpp92j` FOREIGN KEY (`departments_id`) REFERENCES `department_table` (`id`),
  CONSTRAINT `FKskgae846cjxknxwf84akm982r` FOREIGN KEY (`employee_id`) REFERENCES `employee_tbl` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `employee_tbl_departments` */

/*Table structure for table `user_tbl` */

DROP TABLE IF EXISTS `user_tbl`;

CREATE TABLE `user_tbl` (
  `id` int NOT NULL AUTO_INCREMENT,
  `fname` varchar(255) DEFAULT NULL,
  `lname` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKxkjl2orevvtyrqqshcot355j` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `user_tbl` */

insert  into `user_tbl`(`id`,`fname`,`lname`,`password`,`username`,`role`) values 
(2,'Pragya','Poudel','bb3b99dba7f414b3eed222cd8e4ac216','PragyaPoudel','PATIENT'),
(3,'VV','VV','c0055fa4cdc19a2690bfee3643413a7d','VV','ADMIN'),
(4,'PPPP','PPPP','e5a4601548b3e753eb6a6a484af87c03','PPPP',NULL),
(5,'paragya','ppp','3fbf060c9820ff27a50782098f91c54d','paragya','PATIENT');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
