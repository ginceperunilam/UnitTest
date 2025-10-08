package com.unitTest.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name="USERS")
public class User
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="USERS_ID", nullable=false)
	private Long usersId;
	@Column(name="USERS_NAME", length=50)
	private String userName;
	@Column(name="USERS_PASSWORD", length =50)
	private String password;
	@Column(name="USERS_FIRST_NAME", length=50)
	private String firstName;
	@Column(name="USERS_LAST_NAME", length=50)
	private String lastName;
	@Column(name="USERS_EMAIL", length=100)
	private String eMail;
	@Column(name="USERS_PHONE", length=15)
	private String phone;
	@Column(name="USERS_DOB")
	private Date dob;
	@Column(name="DEPARTMENT")
	private Long department;
	@Column(name="REC_STATUS")
	private Long recStatus;
}
