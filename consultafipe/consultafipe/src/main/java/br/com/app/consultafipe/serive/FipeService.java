package br.com.app.consultafipe.serive;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.app.consultafipe.client.FipeFeignClient;
import br.com.app.consultafipe.dto.FipeItem;

@Service
public class FipeService {
	
	private final FipeFeignClient client;
	
	public FipeService(FipeFeignClient client) {
		this.client = client;
	}
	
	public List<FipeItem> marcasCarros(){
		return client.listarMarcas("carros");
	}

}
