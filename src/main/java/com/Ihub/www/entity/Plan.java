package com.Ihub.www.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name="PLAN_MASTER")
public class Plan {

@Id
@GeneratedValue
@Column (name = "PLAN_ID")
private Integer planId;

@Column (name = "PLAN_NAME")
private String planName;

@Column (name = "PLAN_STAR_DATE")
private LocalDate planStartDate;

@Column (name = "PLAN_END_DATE")
private LocalDate planEndDate;

@Column (name = "ACTIVE_SW")
private String activeSW;

@Column (name = "PLAN_CATAGORY_ID")
private Integer planCaragoryId;

@Column (name = "CREATED_BY")
private String createdBy;

@Column (name = "UPDATED_BY")
private String updatedBy;

@Column (name = "CREAT_DATE",updatable=false)
@CreationTimestamp
private LocalDate createDate;

@Column (name = "UPDATE_DATE",insertable=false)
@UpdateTimestamp
private LocalDate updateDate;

}
