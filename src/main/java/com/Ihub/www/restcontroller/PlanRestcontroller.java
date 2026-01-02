package com.Ihub.www.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Ihub.www.entity.Plan;
import com.Ihub.www.prop.AppProperties;
import com.Ihub.www.service.PlanService;

@RestController
public class PlanRestcontroller {

	private PlanService planServices;
	private Map<String, String> messages;
	
	public PlanRestcontroller(PlanService planService, AppProperties appProperties) {
		
		this.planService = planService;
		this.messages = appProperties.getMessages();
		System.out.println(this.messages);
	}
	
	@Autowired
	private PlanService planService;

	@GetMapping("/catagories")

	public ResponseEntity<Map<Integer, String>> planCatagories() {

		Map<Integer, String> catagories = planService.getPlanCategorise();
		return new ResponseEntity<>(catagories, HttpStatus.OK);
	}

	@PostMapping("/plan")
	public ResponseEntity<String> savePlan(@RequestBody Plan plan) {
		boolean isSaved = planService.savePlan(plan);
		String responseMsg;

		
		if (isSaved) {

			responseMsg = messages.get("planSaveSucc");

		} else {
			responseMsg = messages.get("planSaveFail");
		}
		return new ResponseEntity<>(responseMsg, HttpStatus.CREATED);
	}

	@GetMapping("/plans")
	public ResponseEntity<List<Plan>> plans() {
		List<Plan> allPlans = planService.getAllPlans();
		return new ResponseEntity<>(allPlans, HttpStatus.OK);
	}

	@GetMapping("/plan/{planId}")
	public ResponseEntity<Plan> editPlan(@PathVariable Integer planId) {
		Plan plan = planService.getPlanById(planId);
		return new ResponseEntity<>(plan, HttpStatus.OK);
	}

	@DeleteMapping("/plan/{planId}")
	public ResponseEntity<String> deletePlan(@PathVariable Integer planId) {
		boolean isDeleted = planService.deletePlanById(planId);
		String msg = "";
		
		
		if (isDeleted) {
			msg = messages.get("planDeleteSucc");
		} else {
			msg = messages.get("planDeletedFail");
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);

	}

	@PutMapping("/plan")
	public ResponseEntity<String> updatePlan(@RequestBody Plan plan) {
		boolean isUpdate = planService.updatePlan(plan);
		String msg = "";
		
		if (isUpdate) {
			msg = messages.get("planUpdateSucc");

		} else {
			msg = messages.get("planUpdateFail");
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
     
	@PutMapping("/status-changed/{planId}/{status}")
	public ResponseEntity<String> statusChange(@PathVariable Integer planId, @PathVariable String status) {
		boolean planStatusChange = planService.planStatusChange(planId, status);
		String msg = "";
		
		if (planStatusChange) {
			msg = messages.get("planStatusChangeSucc");
		} else {
			msg = messages.get("planStatusChangefail"); 
		}
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}
}
