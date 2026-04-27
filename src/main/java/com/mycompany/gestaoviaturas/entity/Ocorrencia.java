/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

import java.util.Date;

/**
 *
 * @author aluno
 */
public class Ocorrencia {
    private Long idOcorrencia;
    private String tipo;
    private Date data;
    private int hora;
    private String local;
    private String descricao;
    private String status;
    private String sinistro;
    private String prioridade;
    private Viatura veiculo;

    public Ocorrencia(Long idOcorrencia, String tipo, Date data, int hora, String local, String descricao, String status, String sinistro, String prioridade, Viatura veiculo) {
        this.idOcorrencia = idOcorrencia;
        this.tipo = tipo;
        this.data = data;
        this.hora = hora;
        this.local = local;
        this.descricao = descricao;
        this.status = status;
        this.sinistro = sinistro;
        this.prioridade = prioridade;
        this.veiculo = veiculo;
    }
    
    

    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSinistro() {
        return sinistro;
    }

    public void setSinistro(String sinistro) {
        this.sinistro = sinistro;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public Viatura getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Viatura veiculo) {
        this.veiculo = veiculo;
    }
    
    
}
