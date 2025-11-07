package com.login.signinAPI.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.antlr.v4.runtime.misc.NotNull;

public class UsuarioRequestDTO {

    @NotBlank(message = "O nome Não pode ser nulo")
    private  String nome;

    @NotBlank(message = "Você ta fazendo merda")
    private String email;

    @Size(min = 6, max = 20, message = " A senha deve ter entre 6 e 20 caracteres")
    private String password;


    public UsuarioRequestDTO() {
    }

    public UsuarioRequestDTO(String nome, String email, String password) {
        this.nome = nome;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return nome;
    }

    public void setName(String name) {
        this.nome = nome;
    }

    public @NotBlank(message = "Você ta fazendo merda") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Você ta fazendo merda") String email) {
        this.email = email;
    }

    public @Size(min = 6, max = 20, message = " A senha deve ter entre 6 e 20 caracteres") String getPassword() {
        return password;
    }

    public void setPassword(@Size(min = 6, max = 20, message = " A senha deve ter entre 6 e 20 caracteres") String password) {
        this.password = password;
    }
}
