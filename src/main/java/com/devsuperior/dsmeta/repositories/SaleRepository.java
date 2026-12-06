package com.devsuperior.dsmeta.repositories;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.projection.SaleReportProjection;
import com.devsuperior.dsmeta.projection.SaleSummaryProjection;

public interface SaleRepository extends JpaRepository<Sale, Long> {

	@Query( nativeQuery = true, value = "SELECT s.id AS id,s.amount AS amount, s.date AS date,seller.name AS name "
			+ "FROM tb_sales s "
			+ "LEFT JOIN tb_seller seller     ON seller.id = s.seller_id "
			+ "WHERE s.date BETWEEN :minDate AND :maxDate "
			+ "AND (  seller.name  IS NULL   OR UPPER(seller.name) LIKE UPPER(CONCAT('%',:name,'%')  ) ) "
			+ "ORDER BY s.date DESC ")
    Page<SaleReportProjection> searchReport(
            @Param("minDate") LocalDate minDate,
            @Param("maxDate") LocalDate maxDate,
            @Param("name") String name,
            Pageable pageable);
	

	@Query( nativeQuery = true, value = "SELECT t.NAME as sellerName, "
			+ "SUM(s.amount) as total "
			+ "FROM tb_sales s "
			+ "INNER JOIN TB_SELLER t ON (s.SELLER_ID=t.ID) "
			+ "WHERE s.DATE  BETWEEN :minDate AND :maxDate "
			+ "GROUP BY t.name "
			+ "ORDER BY t.name  ASC" )
			Page<SaleSummaryProjection> searchSummary(
		            @Param("minDate") LocalDate minDate,
		            @Param("maxDate") LocalDate maxDate,
		            Pageable pageable);
		
}


