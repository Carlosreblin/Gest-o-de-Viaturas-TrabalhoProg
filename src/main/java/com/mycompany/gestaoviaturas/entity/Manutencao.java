/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

import com.mycompany.gestaoviaturas.entity.enums.TipoManutencao;
import java.util.Date;

/**
 *
 * @author aluno
 */
public class Manutencao {
    private long idManutencao;
    private TipoManutencao tipo;
    private String descricao;
    private Date dataInicio;
    private Date dataFim;
    private int horarioInicio;
    private int horarioFim;
    private double custo;
    private Viatura viatura;

    public Manutencao(long idManutencao, TipoManutencao tipo, String descricao, Date dataInicio, Date dataFim, int horarioInicio, int horarioFim,
            double custo, Viatura viatura) {
        this.idManutencao = idManutencao;
        this.tipo = tipo;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
        this.custo = custo;
        this.viatura = viatura;
    }
    
    

    public long getIdManutencao() {
        return idManutencao;
    }

    public void setIdManutencao(long idManutencao) {
        this.idManutencao = idManutencao;
    }

    public TipoManutencao getTipo() {
        return tipo;
    }

    public void setTipo(TipoManutencao tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim;
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public int getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(int horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public int getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(int horarioFim) {
        this.horarioFim = horarioFim;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }

    public Viatura getViatura() {
        return viatura;
    }

    public void setViatura(Viatura viatura) {
        this.viatura = viatura;
    }
    
    
}