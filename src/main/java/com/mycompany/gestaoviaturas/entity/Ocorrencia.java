/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

import com.mycompany.gestaoviaturas.entity.enums.PrioridadeOcorrencia;
import com.mycompany.gestaoviaturas.entity.enums.StatusOcorrencia;
import com.mycompany.gestaoviaturas.entity.enums.TipoOcorrencia;
import java.util.Date;

/**
 *
 * @author aluno
 */
public class Ocorrencia {
    private Long idOcorrencia;
    private TipoOcorrencia tipo;
    private Date data;
    private int hora;
    private String local;
    private String descricao;
    private StatusOcorrencia status;
    private String sinistro;
    private PrioridadeOcorrencia prioridade;
    private Viatura veiculo;

    public Ocorrencia(Long idOcorrencia, TipoOcorrencia tipo, Date data, int hora, String local, String descricao, StatusOcorrencia status, String sinistro,
            PrioridadeOcorrencia prioridade, Viatura veiculo) {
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

    public TipoOcorrencia getTipo() {
        return tipo;
    }

    public void setTipo(TipoOcorrencia tipo) {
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

    public StatusOcorrencia getStatus() {
        return status;
    }

    public void setStatus(StatusOcorrencia status) {
        this.status = status;
    }

    public String getSinistro() {
        return sinistro;
    }

    public void setSinistro(String sinistro) {
        this.sinistro = sinistro;
    }

    public PrioridadeOcorrencia getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(PrioridadeOcorrencia prioridade) {
        this.prioridade = prioridade;
    }

    public Viatura getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Viatura veiculo) {
        this.veiculo = veiculo;
    }
    
    
}
