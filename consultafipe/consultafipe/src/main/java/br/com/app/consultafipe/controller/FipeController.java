package br.com.app.consultafipe.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.app.consultafipe.dto.FipeItem;
import br.com.app.consultafipe.serive.FipeService;

@RestController
public class FipeController {

	private final FipeService service;

	public FipeController(FipeService service) {
		this.service = service;
	}

	@GetMapping("/fipe/marcas/carros")
	public List<FipeItem> marcasCarros() {
		return service.marcasCarros();
	}
}
