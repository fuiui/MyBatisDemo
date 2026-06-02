package org.example.mybatis;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * CREATE TABLE t_user (
 *   id bigint(20) NOT NULL AUTO_INCREMENT,
 *   name varchar(20) DEFAULT NULL,
 *   salary decimal(8,2) DEFAULT NULL,
 *   hiredate date DEFAULT NULL ,
 *   PRIMARY KEY (id)
 * )ENGINE=InnoDB DEFAULT CHARSET=utf8;
 */
@Data
public class User {
    private Long id;
    private String name;
    private BigDecimal salary;
    private Date hiredate;

    //alt+insert  get/set
}
