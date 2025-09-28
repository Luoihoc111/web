package com.javaweb.repository.imp;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.javaweb.Utils.ConnectionJDBCUtil;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.RentAreaEntity;
@Repository
public class RentAreaRepositoryImpl implements RentAreaRepository {

	@Override
	public List<RentAreaEntity> getValueByBuildingId(Long id) {
		
		String sql =  "Select * from rentarea where rentarea.buildingid ="+ id;
		List<RentAreaEntity> rentAreas = new ArrayList<>();
		 try (Connection conn = ConnectionJDBCUtil.getConnection();
		            Statement stmt = conn.createStatement();
		            ResultSet rs = stmt.executeQuery(sql.toString())){
			 while (rs.next()) {
				    RentAreaEntity areaEntity =  new RentAreaEntity();
				    areaEntity.setValue(rs.getString("value"));
				    rentAreas.add(areaEntity);
	            }
	            }
		 catch(SQLException e) {
			 e.printStackTrace();
		 }
		 return rentAreas;
	
	}

}
