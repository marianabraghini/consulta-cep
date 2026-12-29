//package br.com.escolanovaeratech.consulta_cep.controller;

//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.client.RestTemplate;

//import br.com.escolanovaeratech.consulta_cep.domain.CepDomain;

//@RestController //dizendo que é uma class
//@RequestMapping //dizendo que quero mapear algo
//public class ConsultaController {

    // requisição do tipo GET (recupera dados do servidor -> via cep)
  //  @GetMapping ("/{cep}") //anotation para mapear a requisição - passando uma rota/caminho para acessar
    //retornando um objeto do CepDomain
    //public CepDomain consultaCep(@PathVariable("cep") String cep) { 
      //  RestTemplate restTemplate = new RestTemplate(); //instanciando o RestTemplate para trabalhar com métodos http
        //ResponseEntity<CepDomain> resp = restTemplate.getForEntity(
          //      String.format("https://viacep.com.br/ws/%s/json", cep);
            //    CepDomain.class 
            //);
            //return resp.getBody();
            
    //}
//}


package br.com.escolanovaeratech.consulta_cep.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import br.com.escolanovaeratech.consulta_cep.domain.CepDomain;

@RestController
@RequestMapping("/api/cep/")
public class ConsultaController {

    // Cliente HTTP para realizar requisições ao ViaCEP
    private final RestClient restClient = RestClient.create();

    // Requisição GET para consultar o CEP
    @GetMapping("{cep}")
    public CepDomain consultaCep(@PathVariable("cep") String cep) {

        String url = String.format(
            "https://viacep.com.br/ws/%s/json",
            cep
        );

        CepDomain resposta = restClient.get()
                .uri(url)
                .retrieve()
                .body(CepDomain.class);

        return resposta;
    }
}

