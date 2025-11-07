package com.login.signinAPI.dto;

import com.login.signinAPI.entity.Usuario;

public class UsuarioResponseDTO {

    private String nome;
    private int id;
    private String email;

    public UsuarioResponseDTO(UsuarioResponseDTO user) {
        this.nome = user.getNome();
        this.id = user.getId();
        this.email = user.getEmail();
    }

    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(Usuario usuario) {
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }


}
