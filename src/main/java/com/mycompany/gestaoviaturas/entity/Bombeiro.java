/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

/**
 *
 * @author aluno
 */
public class Bombeiro {
    private Long idBombeiro;
    private String nome;
    private String nomeGuerra;
    private String patente;
    private String matricula;
    private String contato;

    public Bombeiro(Long idBombeiro, String nome, String nomeGuerra, String patente, String matricula, String contato) {
        this.idBombeiro = idBombeiro;
        this.nome = nome;
        this.nomeGuerra = nomeGuerra;
        this.patente = patente;
        this.matricula = matricula;
        this.contato = contato;
    }
    
    public Long getIdBombeiro() {
        return idBombeiro;
    }

    public void setIdBombeiro(Long idBombeiro) {
        this.idBombeiro = idBombeiro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeGuerra() {
        return nomeGuerra;
    }

    public void setNomeGuerra(String nomeGuerra) {
        this.nomeGuerra = nomeGuerra;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }
    
    
    
}
