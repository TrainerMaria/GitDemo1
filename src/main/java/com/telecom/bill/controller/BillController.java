package com.telecom.bill.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class BillController {
	
	private final RestTemplate restTemp;

	public BillController(RestTemplate restTemp) {
		this.restTemp=restTemp;
	}
	
	@GetMapping("/bill")
	public String hiBill() {
		//return "I am Billing Service";
	 // String callingPlan=restTemp.getForObject("http://localhost:8080/plan", String.class);
		String callingPlan=restTemp.getForObject("http://PlanMicroservice/plan", String.class);
		return "Calling Billing service and Plan service says "+callingPlan;
	}

}
