//PASSO 1: CRIAR NOVA FILE (QUE É ESSA)

//PASSO 2: ESCREVER ESSES CÓDIGOS ABAIXO PORQUE TINHA NO VÍDEO
package br.com.escolanovaeratech.consulta_cep.domain;

public class CepDomain {

    //PASSO 3: FAZER UM MOLDE PARA RECEBER INFORMAÇÕES DO VIA CEP
    //OBS:resposta via json -> transformar em objeto 
    // {
    //    "cep": "01001-000",
    //    "logradouro": "Praça da Sé",
    //    "complemento": "lado ímpar",
    //    "unidade": "",
    //    "bairro": "Sé",
    //    "localidade": "São Paulo",
    //    "uf": "SP",
    //    "estado": "São Paulo",
    //    "regiao": "Sudeste",
    //    "ibge": "3550308",
    //    "gia": "1004",
    //    "ddd": "11",
    //    "siafi": "7107"
    // }

    //PASSO 4: VOU PEGAR TODOS OS DADOS QUE PRECISO, POR EX, CEP, LOGRADOUTO, ETC E DAR O MESMO *NOME*
    //OBS: se eu quiser que seja mais rápido, usar a ia do cursor: cmmd + k e escrever o que quero ("baseado nesse json, termine de construir o domain ")

    private String cep;
    private String logradouro;
    private String complemento;
    private String unidade;
    private String bairro;
    private String localidade;
    private String uf;
    private String estado;
    private String regiao;
    private String ibge;
    private String gia;
    private String ddd;
    private String siafi;

    public CepDomain () {

    }

    public CepDomain(String cep, String logradouro, String complemento, String unidade, String bairro, String localidade, String uf, String estado, String regiao, String ibge, String gia, String ddd, String siafi) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.complemento = complemento;
        this.unidade = unidade;
        this.bairro = bairro;
        this.localidade = localidade;
        this.uf = uf;
        this.estado = estado;
        this.regiao = regiao;
        this.ibge = ibge;
        this.gia = gia;
        this.ddd = ddd;
        this.siafi = siafi;
    }

//PASSO 5: CRIAR OS GETTERS E SETTERS
public String getCep() {
    return cep;
}
public void setCep(String cep) {
    this.cep = cep;
}
public String getLogradouro() {
    return logradouro;
}
public void setLogradouro(String logradouro) {
    this.logradouro = logradouro;
}
public String getComplemento() {
    return complemento;
}
public void setComplemento(String complemento) {
    this.complemento = complemento;
}
public String getUnidade() {
    return unidade;
}
public void setUnidade(String unidade) {
    this.unidade = unidade;
}
public String getBairro() {
    return bairro;
}
public void setBairro(String bairro) {
    this.bairro = bairro;
}
public String getLocalidade() {
    return localidade;
}
public void setLocalidade(String localidade) {
    this.localidade = localidade;
}
public String getUf() {
    return uf;
}
public void setUf(String uf) {
    this.uf = uf;
}
public String getEstado() {
    return estado;
}
public void setEstado(String estado) {
    this.estado = estado;
}
public String getRegiao() {
    return regiao;
}
public void setRegiao(String regiao) {
    this.regiao = regiao;
}
public String getIbge() {
    return ibge;
}
public void setIbge(String ibge) {
    this.ibge = ibge;
}
public String getGia() {
    return gia;
}
public void setGia(String gia) {
    this.gia = gia;
}
public String getDdd() {
    return ddd;
}
public void setDdd(String ddd) {
    this.ddd = ddd;
}
public String getSiafi() {
    return siafi;
}
public void setSiafi(String siafi) {
    this.siafi = siafi;
}
}