package br.com.JAVA_GAME1.model.personagem;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

import br.com.JAVA_GAME1.model.reliquia.Reliquia;

public abstract class Personagem {

    public static final String NOME_PADRAO = "Desconhecido";
    public static final int TAMANHO_MAXIMO_NOME = 20;
    public static final int VIDA_INICIAL = 100;
    public static final int NIVEL_INICIAL = 1;
    private static final int XP_POR_NIVEL = 100;
    private static final int VIDA_MAXIMA_EXTRA_POR_NIVEL = 20;

    private String nome = NOME_PADRAO;
    private int vida;
    private int vidaMaxima;
    private int nivel;
    private int pontosXP;
    private final Set<Reliquia> reliquias = new LinkedHashSet<>();

    protected Personagem(int vida, int nivel, int pontosXP) {
        if (vida <= 0 || nivel < 1 || pontosXP < 0) {
            throw new IllegalArgumentException("Atributos iniciais inválidos");
        }
        this.vida = vida;
        this.vidaMaxima = vida;
        this.nivel = nivel;
        this.pontosXP = pontosXP;
    }

    // CONTRATO QUE TODAS AS CLASSES FILHAS DEVEM IMPLEMENTAR
    public abstract TipoPersonagem getTipo();

    // texto que vai ser exibido na tela para o usuario com a descricao dos
    // atributos
    public abstract String getDescricaoAtributo();

    // metodo que vai ser implementado nas classes filhas para aprimorar os
    // atributos
    protected abstract void aprimorarAtributo();

    // ----------------
    // Sobrescritos pelas filhas de acordo com a regra de negocio
    protected int calcularXPComBonus(int xpBase) {
        return xpBase;
    }

    protected int calcularDanoRecebido(int danoBase) {
        return danoBase;
    }

    protected int calcularCura(int curaBase) {
        return curaBase;
    }

    // ----------------
    // Ações do personagem
    /**
     * 
     * 
     * @return a vida real do personagem
     */
    public int sofrerDesgaste(int quantidade) {
        validarNaoNegativo(quantidade, "Desgaste");

        int desgaste = Math.min(vida, quantidade);
        vida -= desgaste;
        return desgaste;
    }

    /**
     * 
     * 
     * @return a vida realmente recuperada
     */
    public int recuperarVida(int quantidade) {
        validarNaoNegativo(quantidade, "Cura");

        int cura = Math.min(vidaMaxima - vida, calcularCura(quantidade));
        vida += cura;
        return cura;
    }

    public void coletarReliquia(Reliquia reliquia) {
        if (reliquia == null) {
            throw new IllegalArgumentException("Reliquia não pode ser nula");
        }
        reliquias.add(reliquia);
    }

    public boolean possuiTodasReliquias(int totalDeReliquias) {
        return reliquias.size() >= totalDeReliquias;
    }

    public boolean isVivo() {
        return vida > 0;
    }

    private void subirNivel() {
        nivel++;
        int vidaExtra = VIDA_MAXIMA_EXTRA_POR_NIVEL + nivel * 2;
        vidaMaxima += vidaExtra;
        vida += vidaExtra;
        aprimorarAtributo();
    }

    private void validarNaoNegativo(int valor, String campo) {
        if (valor < 0) {
            throw new IllegalArgumentException(campo + " não pode ser negativo");
        }
    }

    // getters e setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        if (nome.trim().length() > TAMANHO_MAXIMO_NOME) {
            throw new IllegalArgumentException("Nome não pode ter mais de " + TAMANHO_MAXIMO_NOME + " caracteres");
        }
        this.nome = nome.trim();
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }

    public int getPontosXP() {
        return pontosXP;
    }

    public int getXpParaProximoNivel() {
        return XP_POR_NIVEL * nivel;
    }

    public Set<Reliquia> getReliquias() {
        return Collections.unmodifiableSet(reliquias);
    }
}