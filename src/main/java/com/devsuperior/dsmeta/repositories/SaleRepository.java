package com.devsuperior.dsmeta.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.projection.SaleReportProjection;

public interface SaleRepository extends JpaRepository<Sale, Long> {

	
	@Query("""
		    SELECT
		        obj.id AS id,
		        obj.amount AS amount,
		        obj.date AS date,
		        obj.seller.name AS name
		    FROM Sale obj
		    """)
		List<SaleReportProjection> searchReport();
	
	
	
}
