package br.com.escolanovaeratech.consulta_cep.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //dizendo que é uma class
@RequestMapping //dizendo que quero mapear algo
public class ConsultaController {
    // requisição do tipo GET (recupera dados do servidor)
    @GetMapping ("/boasvindas") //anotation para mapear a requisição GET
    public String boasvindas() {
        return "Bem vindo a API de consulta de CEP";
        
    }
}