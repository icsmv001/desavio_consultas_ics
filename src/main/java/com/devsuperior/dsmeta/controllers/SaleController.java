package com.devsuperior.dsmeta.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.dto.SaleReportDTO;
import com.devsuperior.dsmeta.dto.SaleSummaryDTO;
import com.devsuperior.dsmeta.services.SaleService;


@RestController
@RequestMapping(value = "/sales")
public class SaleController {
	@Autowired
	private SaleService service;
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<SaleMinDTO> findById(@PathVariable Long id) {
		SaleMinDTO dto = service.findById(id);
		return ResponseEntity.ok(dto);
	}

// CONSULTAS INDIVIDUAIS 
// GET /sales/report ( SE NAO FOR INFORMADO PARAMETROS DE DATA, RETORNAR PERIODO DE UM ANO RETROATIVO).
// GET /sales/report?minDate=2022-05-01&maxDate=2022-05-31&name=odinson 
	@GetMapping(value = "/report")
	public ResponseEntity<Page<SaleReportDTO>> searchReport(

	        @RequestParam(required = false) String minDate,
	        @RequestParam(required = false) String maxDate,
	        @RequestParam(required = false) String name,
	        @PageableDefault(size = 10) Pageable pageable) {

	    Page<SaleReportDTO> list =
	    		service.searchReport(minDate, maxDate, name, pageable);
	    return ResponseEntity.ok(list);
	}
	
	

// CONSULTAS POR TOTALIZACAO "SUMARIZADAS:
// GET /sales/summary?minDate=2022-01-01&maxDate=2022-06-30 
// GET /sales/summary 
	
	@GetMapping(value = "/summary")
	
	public ResponseEntity<Page<SaleSummaryDTO>> searchSummary(
	        @RequestParam(required = false) String minDate,
	        @RequestParam(required = false) String maxDate,
	        @PageableDefault(size = 10) Pageable pageable) {
     	    Page<SaleSummaryDTO> list = service.searchSummary(minDate, maxDate,  pageable);
	    return ResponseEntity.ok(list);
	}
	
	
	
	
	
	
	
	
	
}




