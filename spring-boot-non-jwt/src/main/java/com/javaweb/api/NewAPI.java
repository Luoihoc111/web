package com.javaweb.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaweb.model.BuildingDTO;
import com.javaweb.service.BuildingService;

@RestController	
@PropertySource("classpath:application.properties")

public class NewAPI {
    @Autowired
	private BuildingService buildingService;


	@GetMapping(value="/api/building/")
    public List<BuildingDTO> getBuilding (@RequestParam Map<String, Object> params,
    		@RequestParam(name="typecode", required = false) List<String> typecode ) {
		List<BuildingDTO> result = buildingService.findAll(params,typecode);
       return result;	
}
	
 }	
 