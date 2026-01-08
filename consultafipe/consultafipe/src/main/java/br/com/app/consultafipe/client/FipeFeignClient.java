package br.com.app.consultafipe.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.app.consultafipe.dto.FipeItem;
import br.com.app.consultafipe.dto.ModelosResponse;
import br.com.app.consultafipe.dto.VeiculoValorResponse;

@FeignClient(name = "fipe", url = "${fipe.base-url}")
public interface FipeFeignClient {

	@GetMapping("/{tipo}/marcas")
	List<FipeItem> listarMarcas(@PathVariable("tipo") String tipo);

	@GetMapping("/{tipo}/marcas/{marcaId}/modelos")
	ModelosResponse listarModelos(@PathVariable("tipo") String tipo, 
			                      @PathVariable("marcaId") String marcaId);

	@GetMapping("/{tipo}/marcas/{marcaId}/modelos/{modeloId}/anos")
	List<FipeItem> listarAnos(@PathVariable("tipo") String tipo, 
							  @PathVariable("marcaId") String marcaId,
							  @PathVariable("modeloId") String modeloId);

	@GetMapping("/{tipo}/marcas/{marcaId}/modelos/{modeloId}/anos/{anoId}")
	VeiculoValorResponse consultarValor(@PathVariable("tipo") String tipo, 
			                            @PathVariable("marcaId") String marcaId,
			                            @PathVariable("modeloId") String modeloId, 
			                            @PathVariable("anoId") String anoId);

}
