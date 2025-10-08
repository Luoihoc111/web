package com.javaweb.repository.imp;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Repository;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
@Repository

@PropertySource("classpath:application.properties")

public class JDBCBuildingRepositoryImpl implements BuildingRepository {
	@Value("${spring.datasource.url}")
	private String DB_URL;

	@Value("${spring.datasource.username}")
	private String USER;

	@Value("${spring.datasource.password}")
	private String PASS ;
	    public static void joinTable(BuildingSearchBuilder buildingSearchBuilder,StringBuilder sql) {
	   	 Long staffId =  buildingSearchBuilder.getStaffId();
	    	if(staffId != null) {
	    		sql.append(" join assignmentbuilding on b.id = assignmentbuilding.buildingid ");
	    	}
	    	List<String> typeCode = buildingSearchBuilder.getTypeCode();
	    	if(typeCode != null && typeCode.size() !=0 ) {
	    		sql.append(" join buildingrenttype on b.id = buildingrenttype.buildingid");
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
	                 		else if(item.getType().getName().equals("java.lang.String")) {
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
	    		where.append(" and b.rentprice >= "+rentPriceFrom+" " );
	    	}
	    	if(rentPriceTo!=null) {
	    		where.append(" and b.rentprice <= "+rentPriceTo+" " );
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
	        try (Connection conn  = DriverManager.getConnection(DB_URL, USER, PASS);
	            Statement stmt = conn.createStatement();
	            ResultSet rs = stmt.executeQuery(sql.toString())){
	            while (rs.next()) {
	            	 BuildingEntity buildingEntity = new BuildingEntity();
	            	    buildingEntity.setId(rs.getLong("id"));
	            	    buildingEntity.setName(rs.getString("name"));
	            	    buildingEntity.setWard(rs.getString("ward"));  	 
	            	    buildingEntity.setStreet(rs.getString("street"));	            	  
	            	    buildingEntity.setManagerName(rs.getString("managername"));
	            	    buildingEntity.setManagerPhoneNumber(rs.getString("managerphonenumber"));
	            	   
	            	    result.add(buildingEntity);
	            }
	            }
	         catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return result;
	}

		


    
}
