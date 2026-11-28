package com.devsuperior.dsmeta.dto;

import java.time.LocalDate;
import java.util.Objects;

import com.devsuperior.dsmeta.entities.Sale;

public class SaleReportDTO {
	
	private Long id;
	private Double amount;
	private LocalDate date;
	private String name;
	
	public SaleReportDTO(Long id, Double amount, LocalDate date, String name) {
		super();
		this.id = id;
		this.amount = amount;
		this.date = date;
		this.name = name;
	}
	
	
	public SaleReportDTO(Sale entity) {
		id = entity.getId();
		amount = entity.getAmount();
		date =  entity.getDate();
		name = entity.getSeller().getName();
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Double getAmount() {
		return amount;
	}


	public void setAmount(Double amount) {
		this.amount = amount;
	}


	public LocalDate getDate() {
		return date;
	}


	public void setDate(LocalDate date) {
		this.date = date;
	}

	
	
	 public String getName() {
	        return name;
	    }

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SaleReportDTO other = (SaleReportDTO) obj;
		return Objects.equals(id, other.id);
	}

	
	
	
	
	
	
	
	
	
}
