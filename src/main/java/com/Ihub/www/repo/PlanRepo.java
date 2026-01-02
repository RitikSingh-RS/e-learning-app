package com.Ihub.www.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ihub.www.entity.Plan;

public interface PlanRepo extends JpaRepository<Plan, Integer>
{

}
