package com.javaweb.converter;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.javaweb.Utils.MapUtil;
import com.javaweb.builder.BuildingSearchBuilder;

@Component
public class BuildingSearchBuilderConverter {
	public BuildingSearchBuilder toBuildingSearchBuilderConverte(Map<String,Object> params,List<String> typeCode) {
		BuildingSearchBuilder buildingSearchBuilder = new BuildingSearchBuilder.Builder()
				                                                               .setName(MapUtil.getObject(params, "name", String.class))
				                                                               .setFloorArea(MapUtil.getObject(params, "floorArea", Long.class))
				                                                               .setWard(MapUtil.getObject(params, "ward", String.class))
				                                                               .setStreet(MapUtil.getObject(params, "street", String.class))
				                                                               .setNumberOfBasement(MapUtil.getObject(params, "numberOfBasement", Integer.class))
				                                                               .setDistrictID(MapUtil.getObject(params, "districtID", String.class))
				                                                               .setTypeCode(typeCode)
				                                                               .setManagerName(MapUtil.getObject(params, "managerName", String.class))
				                                                               .setManagerPhoneNumber(MapUtil.getObject(params, "managerPhonenumber", String.class))
				                                                               .setRentPriceTo(MapUtil.getObject(params, "rentPriceTo", Long.class))
				                                                               .setRentPriceFrom(MapUtil.getObject(params, "rentPriceFrom", Long.class))
				                                                               .setAreaFrom(MapUtil.getObject(params, "areaFrom", Long.class))
				                                                               .setAreaTo(MapUtil.getObject(params, "areaIo", Long.class))
				                                                               .setStaffId(MapUtil.getObject(params, "staffId", Long.class))
				                                                               .build();

		return buildingSearchBuilder; 
}
}
