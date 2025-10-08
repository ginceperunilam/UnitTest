package com.unitTest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unitTest.service.UnitTestService;

@RestController
public class UnitTestController
{

	@Autowired
	UnitTestService unitTestService;
	
	@GetMapping("/userNames")
	public List<String> getUserNames()
	{
		return unitTestService.processUsers();
	}
}
