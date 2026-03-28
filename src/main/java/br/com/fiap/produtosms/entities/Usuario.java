package br.com.fiap.produtosms.entities;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Usuario {

    @Id
    private String login;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "usuarios_roles", joinColumns = @JoinColumn(name = "login"))
    @Column(name = "role")
    private Set<String> roles;

    public Usuario() {
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}