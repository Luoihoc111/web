package com.javaweb.converter;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.javaweb.model.BuildingDTO;
import com.javaweb.repository.DistrictRepository;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.repository.entity.RentAreaEntity;

@Service
@Component
public class BuildingDTOConverter {

	@Autowired
	private ModelMapper modelMapper;
	public BuildingDTO toBuildingDTO(BuildingEntity item) {
		BuildingDTO building = modelMapper.map(item,BuildingDTO.class);
		building.setName(item.getName());
	    building.setAddress(item.getStreet()+","+item.getWard()+","+item.getDistrict().getName());
		List<RentAreaEntity> rentAreas = item.getItems();
		String arearesult = rentAreas.stream().map(id1 -> id1.getValue().toString()).collect(Collectors.joining(","));
		building.setRentarea(arearesult);
	    return building;
	}
}
