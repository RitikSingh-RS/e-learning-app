package com.Ihub.www.entity;

import java.time.LocalDate;
import java.time.LocalTime;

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
@Table (name="PLANE_CATAGORY")
public class PlaneCatagory {
	@Id
	@GeneratedValue
    @Column (name= "CATAGORY_ID")
	private Integer catagoryID;
	@Column (name="CATAGORY_NAME")
	private String catagoryName;
	@Column (name= "ACTIVE_SW")
	private String activeSw;
	@Column (name= "CREATED_BY")
	private String  createdBy;
	@Column (name="UPDATED_BY")
	private String  updatedBy;
	
	@Column (name= "CREATE_DATE", updatable=false)
	@CreationTimestamp
	private LocalDate createDate;
	@Column (name="CREATE_TIME", insertable=false)
	@UpdateTimestamp
	private LocalTime  createTime;
	
}

 