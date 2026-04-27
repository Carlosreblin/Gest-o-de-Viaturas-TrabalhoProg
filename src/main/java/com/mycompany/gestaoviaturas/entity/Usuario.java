/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoviaturas.entity;

import com.mycompany.gestaoviaturas.entity.enums.PerfilUser;

/**
 *
 * @author aluno
 */
public class Usuario {
    private Long idUsuario;
    private String login;
    private String password;
    private PerfilUser perfil;

    public Usuario(Long idUsuario, String login, String password, PerfilUser perfil) {
        this.idUsuario = idUsuario;
        this.login = login;
        this.password = password;
        this.perfil = perfil;
    }
    
    

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public PerfilUser getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUser perfil) {
        this.perfil = perfil;
    }
    
    
}
