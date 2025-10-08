package com.unitTest.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unitTest.repository.UnitTestRepository;

@Service
public class UnitTestService
{
	@Autowired
	UnitTestRepository unitTestRepository;
	
	public List<String> processUsers()
	{
		List<String> userNames = unitTestRepository.findUserNames();
		
		List<String> result = userNames.stream().filter(name -> name.contains("n")).collect(Collectors.toList());
		System.out.println(result);
		return result;
	}
}
