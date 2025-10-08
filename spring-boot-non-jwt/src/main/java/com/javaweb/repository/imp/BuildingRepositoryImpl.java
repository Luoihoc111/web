package com.javaweb.repository.imp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
@Repository
@Primary
public class BuildingRepositoryImpl implements BuildingRepository {
    @PersistenceContext
    private EntityManager entityManager;
	@Override
	public List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder) {
		// TODO Auto-generated method stub
		//JPQL : JPA Query Language
		//String sql = "FROM BuildingEntity b where b.id = 1";
		//Query query =   entityManager.createQuery(sql,BuildingEntity.class);
		
		//SQL Native
		String sql = "Select * FROM BuildingEntity b where b.name  like '%building%'";
		Query query =   entityManager.createNativeQuery(sql,BuildingEntity.class);
		return query.getResultList();
	}

}
