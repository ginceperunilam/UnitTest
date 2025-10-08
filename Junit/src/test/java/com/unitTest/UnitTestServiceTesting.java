package com.unitTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.unitTest.repository.UnitTestRepository;
import com.unitTest.service.UnitTestService;

@ExtendWith(MockitoExtension.class)   // Enables Mockito in JUnit 5
class UnitTestServiceTesting
{
	 @Mock
	 private UnitTestRepository unitTestRepository;
	 
	 @InjectMocks
	 private UnitTestService userTestService;  // Class under test
	 
	@Test
	@DisplayName("Its my new Junit test class")
	public void processUsersTest()
	{
		// when we call findUserNames() method in UnitTestRepository it will return the result 
		//mockNames instead of working actual code
        List<String> mockNames = Arrays.asList("John", "David", "Nancy", "Alex", "Sam");
        when(unitTestRepository.findUserNames()).thenReturn(mockNames);
        
        
        // Act - call service
        List<String> result = userTestService.processUsers();
        
        System.out.println("processUsersTest:"+result);
        // Assert - verify filtering
        assertEquals(Arrays.asList("John", "Nancy"), result); // adjust expected
        
        assertTrue(result.stream().allMatch(name -> name.contains("n")));
        
        // Verify repository was called once
        verify(unitTestRepository, times(1)).findUserNames();

        
	}
}
