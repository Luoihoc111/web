package com.javaweb.repository.imp;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.javaweb.Utils.ConnectionJDBCUtil;
import com.javaweb.Utils.NumberUtil;
import com.javaweb.Utils.StringUtil;
import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
@Repository

public class BuildingRepositoryImpl implements BuildingRepository {
	    public static void joinTable(BuildingSearchBuilder buildingSearchBuilder,StringBuilder sql) {
	   	 Long staffId =  buildingSearchBuilder.getStaffId();
	    	if(staffId != null) {
	    		sql.append(" join assignmentbuilding on b.id = assignmentbuilding.buildingid ");
	    	}
	    	List<String> typeCode = buildingSearchBuilder.getTypeCode();
	    	if(typeCode != null && typeCode.size() !=0 ) {
	    		sql.append(" join buildingrenttype on b.id = buildingrenttype.buildingid ");
	    		sql.append(" join renttype on renttype.id =  buildingrenttype.renttypeid");
	    	}
	    	Long rentareaTo = buildingSearchBuilder.getAreaTo();
	    	Long rentareaFrom = buildingSearchBuilder.getAreaFrom();
	    	if(rentareaTo != null || rentareaFrom != null ) {
	    		sql.append(" join rentarea on rentarea.buildingid = b.id");
	    	
	    	
	    	}
    	
	    	
	    }

	    public static void queryNomal(BuildingSearchBuilder buildingSearchBuilder,StringBuilder where) {

	    	try {
	    		Field[] fields = BuildingSearchBuilder.class.getDeclaredFields();
	    		for(Field item : fields) {
	    			item.setAccessible(true);
	    			String fieldname = item.getName();
	    			if(!fieldname.equals("staffId")&&!fieldname.equals("typecode")&&!fieldname.startsWith("area")&&!fieldname.startsWith("rentPrice")) {
	                	Object value = item.get(buildingSearchBuilder);
	                	if(value!=null) {
	                		if(item.getType().getName().equals("java.lang.Long") || item.getType().getName().equals("java.lang.Integer") ) {
	                			where.append("and b."+fieldname+" = "+value+" ");
	                		}
	                 		else if(item.getType().getName().equals("java.lang.String	")) {
	                            where.append("and b."+fieldname+" like '%"+value+"%' ");           			
	                		}
	    			
	    		}
	    			}
	    		}
	    	}
	    	catch(Exception ex) {
	    		ex.printStackTrace();
	    	}
	    }
	    
	   public static void queryHard(BuildingSearchBuilder buildingSearchBuilder,StringBuilder where) {
		   Long staffId = buildingSearchBuilder.getStaffId();
	    	if(staffId != null) {
	    		where.append(" and assignmentbuilding.staffid = "+staffId+" " );
	    	}
	    	Long rentareaTo = buildingSearchBuilder.getAreaTo();
	    	Long rentareaFrom = buildingSearchBuilder.getAreaFrom();
	    	if(rentareaTo != null || rentareaFrom != null) {
	    	if(rentareaFrom != null) {
	    		where.append(" and rentarea.value >= "+rentareaFrom+" " );
	    		System.out.print(where);
	    	}
	    	if(rentareaTo != null) {
	    		where.append(" and rentarea.value <= "+rentareaTo+" " );
	    	}
	    	}
	    	Long rentPriceTo = buildingSearchBuilder.getRentPriceTo();
	    	Long rentPriceFrom = buildingSearchBuilder.getRentPriceFrom();
	    	if(rentPriceTo != null || rentPriceFrom != null) {
	    	if(rentPriceFrom!=null) {
	    		where.append(" and rentarea.Price >= "+rentPriceFrom+" " );
	    	}
	    	if(rentPriceTo!=null) {
	    		where.append(" and rentarea.Price <= "+rentPriceTo+" " );
	    	}
	    	}
	    	List<String> typeCode = buildingSearchBuilder.getTypeCode();
	    	if (typeCode != null && typeCode.size() != 0) {
	    	    where.append(" AND (");
	    	    String sql1 = typeCode.stream()
	    	            .map(it -> "renttype.code Like '%" + it + "%' ")
	    	            .collect(Collectors.joining(" OR "));
	    	    where.append(sql1);
	    	    where.append(" ) ");
	    	}

	   }
	    
		public List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder) {	         	
	    	StringBuilder sql = new StringBuilder("SELECT DISTINCT b.id, b.name, b.districtid, b.street, b.ward, b.numberofbasement, b.floorarea, b.direction, b.level, b.rentprice, b.rentpricedescription, b.managername, b.managerphonenumber from estatebasic.building b ");
	        joinTable(buildingSearchBuilder,sql);
	    	StringBuilder where = new StringBuilder(" Where 1=1 ");
	    	queryNomal(buildingSearchBuilder,where);
	    	queryHard(buildingSearchBuilder,where);
	    	sql.append(where);
	    	System.out.print(sql);
	        List<BuildingEntity> result = new ArrayList<>();
	        try (Connection conn = ConnectionJDBCUtil.getConnection();
	            Statement stmt = conn.createStatement();
	            ResultSet rs = stmt.executeQuery(sql.toString())){
	            while (rs.next()) {
	            	 BuildingEntity buildingEntity = new BuildingEntity();
	            	    buildingEntity.setId(rs.getLong("b.id"));
	            	    buildingEntity.setName(rs.getString("b.name"));
	            	    buildingEntity.setWard(rs.getString("b.ward"));
	            	    buildingEntity.setDistrictid(rs.getLong("b.districtid"));
	            	    buildingEntity.setStreet(rs.getString("b.street"));
	            	    buildingEntity.setFloorArea(rs.getLong("b.floorarea"));
	            	    buildingEntity.setRentPrice(rs.getLong("b.rentprice"));
	            	    buildingEntity.setManagerName(rs.getString("b.managername"));
	            	    buildingEntity.setManagerPhoneNumber(rs.getString("b.managerphonenumber"));
	            	    buildingEntity.setNumberOfBasement(rs.getInt("b.numberofbasement"));
	            	    result.add(buildingEntity);
	            }
	            }
	         catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return result;
	}

		


    
}
