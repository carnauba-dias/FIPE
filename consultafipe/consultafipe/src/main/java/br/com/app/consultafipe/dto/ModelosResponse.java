package br.com.app.consultafipe.dto;
import java.util.List;

public record ModelosResponse( 
		List<FipeItem> modelos,
		List<FipeItem> anos
		) {}
