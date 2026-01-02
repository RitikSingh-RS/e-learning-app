package com.Ihub.www.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ihub.www.entity.Plan;
import com.Ihub.www.entity.PlaneCatagory;
import com.Ihub.www.repo.PlanCatagoryRepo;
import com.Ihub.www.repo.PlanRepo;

@Service
public class PlanServiceImpl implements PlanService {
	
	@Autowired
	private PlanRepo planRepo;
	
	@Autowired
	private PlanCatagoryRepo planCatagoryRepo;

	@Override
	public Map<Integer, String> getPlanCategorise() {
	List<PlaneCatagory> catagories	= planCatagoryRepo.findAll();
	Map<Integer, String> catagoryMap = new HashMap<>();
	
	catagories.forEach(catagory ->{
		catagoryMap.put(catagory.getCatagoryID(), catagory.getCatagoryName());
	});
		return catagoryMap;
	}

	@Override
	public boolean savePlan(Plan plan) {
		Plan save=planRepo.save(plan);
		 return save.getPlanId()!=null;
		
	}

	@Override
	public List<Plan> getAllPlans() {
		
		return planRepo.findAll();
	}

	@Override
	public Plan getPlanById(Integer PlanId) {
		 Optional<Plan> findById = planRepo.findById(PlanId);
		 
		 if (findById.isPresent()) {
			 
			return findById.get();
		}
		return null;
	}

	@Override
	public boolean updatePlan(Plan plan) {
		 planRepo.save(plan);
		return plan.getPlanId()!=null;
	}

	@Override
	public boolean deletePlanById(Integer planId) {
		
		boolean status = false;
		try {
			planRepo.deleteById(planId);
			status= true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return status;
	}

	@Override
	public boolean planStatusChange(Integer planId, String status) {
		Optional<Plan> findById = planRepo.findById(planId);
		if (findById.isPresent()) {
			Plan plan = findById.get();
			plan.setActiveSW(status);
			planRepo.save(plan);
			return true;
		}
		
		return false;
	}

	
}
 