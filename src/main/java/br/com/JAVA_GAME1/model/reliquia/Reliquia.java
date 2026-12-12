package br.com.JAVA_GAME1.model.reliquia;

import java.util.Objects;

public class Reliquia {

    private String nome;
    private String descricao;

    public Reliquia(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, descricao);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Reliquia reliquia = (Reliquia) o;
        return Objects.equals(nome, reliquia.nome) && Objects.equals(descricao, reliquia.descricao);
    }
}