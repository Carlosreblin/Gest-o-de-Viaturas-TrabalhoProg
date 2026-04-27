/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aluno
 */
public class Equipe {
    private Long idEquipe;
    private List<Bombeiro> bombeiros = new ArrayList<>();

    public Equipe(Long idEquipe) {
        this.idEquipe = idEquipe;
    }
    
    

    public Long getIdEquipe() {
        return idEquipe;
    }

    public void setIdEquipe(Long idEquipe) {
        this.idEquipe = idEquipe;
    }

    public List<Bombeiro> getBombeiros() {
        return bombeiros;
    }

    public void setBombeiros(List<Bombeiro> bombeiros) {
        this.bombeiros = bombeiros;
    }
    
    
}
