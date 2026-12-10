package com.devsuperior.dsmeta.services;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.dto.SaleReportDTO;
import com.devsuperior.dsmeta.dto.SaleSummaryDTO;
import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.projection.SaleReportProjection;
import com.devsuperior.dsmeta.projection.SaleSummaryProjection;
import com.devsuperior.dsmeta.repositories.SaleRepository;

@Service
public class SaleService {

	@Autowired
	private SaleRepository repository;

	public SaleMinDTO findById(Long id) {
		Optional<Sale> result = repository.findById(id);
		Sale entity = result.get();
		return new SaleMinDTO(entity);
	}

	// Relatorio de vendas analitico Paginado

	@Transactional(readOnly = true)
	public Page<SaleReportDTO> searchReport(String minDate, String maxDate, String name, Pageable pageable) {
		// ----------------------------------------------------------------------------------------------
        // No service, pegamos os parametros informados no controller, e aplicamos as regras de negocio,
		// pertinentes, tratativas, deparas, etc...
		// o resultado final, é o que sera enviado para o repository ja transformado, para acesso ao bd e 
		// realizar a devida persistencia.
		// -----------------------------------------------------------------------------------------------
		// 1. variavel TODAY, para receber Data atual do sistema
		LocalDate today = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());

		// 2. variavel fim, para receber data final informad ou data corrente,
		// usando operador ternário (? :)
		LocalDate fim = (maxDate != null && !maxDate.isBlank()) ? LocalDate.parse(maxDate) : today;

		// 3. variavel inicio, se nao informado, recebe data de 1 ano antes da data
		// final, usando operador ternário (? :)
		LocalDate inicio = (minDate != null && !minDate.isBlank()) ? LocalDate.parse(minDate) : fim.minusYears(1L);

		// 4. Nome do vendedor, Se não informado, utiliza texto vazio, usando operador
		// ternário (? :)
		// -----------------------------------------------------
		String nome = (name != null) ? name : "";

		Page<SaleReportProjection> page = repository.searchReport(inicio, fim, nome, pageable );
		return page.map(projection -> new SaleReportDTO(
						projection.getId(), 
						projection.getAmount(),
				        projection.getDate(),
				        projection.getSellerName()));
				        
	}
	
	// Relatorio de vendas sintatico/sumarizado/ Sem Paginacao - ok
	
	@Transactional(readOnly = true)
	public List<SaleSummaryDTO> searchSummary(String minDate, String maxDate) {

		// -----------------------------------------------------
		// 1. Data atual do sistema
		// -----------------------------------------------------
		LocalDate today = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());

		// -----------------------------------------------------
		// 2. Data final
		// Se não informada, utiliza a data atual.
		// -----------------------------------------------------
		LocalDate fim = (maxDate != null && !maxDate.isBlank()) ? LocalDate.parse(maxDate) : today;

		// -----------------------------------------------------
		// 3. Data inicial
		// Se não informada, utiliza 1 ano antes da data final.
		// -----------------------------------------------------
		LocalDate inicio = (minDate != null && !minDate.isBlank()) ? LocalDate.parse(minDate) : fim.minusYears(1L);

		// -----------------------------------------------------
		// 5. Consulta ao banco com os parâmetros tratados
		// -----------------------------------------------------

		List<SaleSummaryProjection> list = repository.searchSummary(inicio, fim);

		return list.stream()
				.map(projection -> new SaleSummaryDTO(
						projection.getSellerName(), 
						projection.getTotal()))
				      .toList();

	}

}
