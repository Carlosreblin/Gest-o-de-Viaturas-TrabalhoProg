/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

import com.mycompany.gestaoviaturas.entity.enums.PrefixoViatura;
import com.mycompany.gestaoviaturas.entity.enums.StatusViatura;
import com.mycompany.gestaoviaturas.entity.enums.TipoViatura;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author aluno
 */
public class Viatura {
    private long id;
    private TipoViatura tipo;
    private PrefixoViatura prefixo;
    private String placa;
    private String modelo;
    private Date anoFabricacao;
    private StatusViatura status;
    private double quilometragemAtual;
    private String localizacaoAtual;
    private List<Manutencao> manutencoes = new ArrayList<>();
    private List<Ocorrencia> ocorrencias = new ArrayList<>();

    public Viatura(long id, TipoViatura tipo, PrefixoViatura prefixo, String placa, String modelo, Date anoFabricacao, StatusViatura status,
            double quilometragemAtual, String localizacaoAtual) {
        this.id = id;
        this.tipo = tipo;
        this.prefixo = prefixo;
        this.placa = placa;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.status = status;
        this.quilometragemAtual = quilometragemAtual;
        this.localizacaoAtual = localizacaoAtual;
    }

    
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TipoViatura getTipo() {
        return tipo;
    }

    public void setTipo(TipoViatura tipo) {
        this.tipo = tipo;
    }

    public PrefixoViatura getPrefixo() {
        return prefixo;
    }

    public void setPrefixo(PrefixoViatura prefixo) {
        this.prefixo = prefixo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Date getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(Date anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public StatusViatura getStatus() {
        return status;
    }

    public void setStatus(StatusViatura status) {
        this.status = status;
    }

    public double getQuilometragemAtual() {
        return quilometragemAtual;
    }

    public void setQuilometragemAtual(double quilometragemAtual) {
        this.quilometragemAtual = quilometragemAtual;
    }

    public String getLocalizacaoAtual() {
        return localizacaoAtual;
    }

    public void setLocalizacaoAtual(String localizacaoAtual) {
        this.localizacaoAtual = localizacaoAtual;
    }

    public List<Manutencao> getManutencoes() {
        return manutencoes;
    }

    public void setManutencoes(List<Manutencao> manutencoes) {
        this.manutencoes = manutencoes;
    }

    public List<Ocorrencia> getOcorrencias() {
        return ocorrencias;
    }

    public void setOcorrencias(List<Ocorrencia> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }
    
    
}
