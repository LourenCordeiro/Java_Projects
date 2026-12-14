package br.com.JAVA_GAME1.model.personagem;

public class Cientista extends Personagem {

    public static final int INTELIGENCIA_INICIAL = 2;
    private static final int INTELIGENCIA_POR_NIVEL = 2;
    private static final int PERCENTUAL_POR_PONTO = 10;

    private int inteligencia;

    public Cientista() {
        this(VIDA_INICIAL, NIVEL_INICIAL, 0, INTELIGENCIA_INICIAL);
    }

    public Cientista(int vida, int nivel, int pontosXP, int inteligencia) {
        super(vida, nivel, pontosXP);
        setInteligencia(inteligencia);
    }

    @Override
    public TipoPersonagem getTipo() {
        return TipoPersonagem.CIENTISTA;
    }

    @Override
    public String getDescricaoAtributo() {
        return "Inteligencia: " + inteligencia + " (+ " + getBonusCuraPercentual() + "% de cura)";
    }

    @Override
    protected int calcularCura(int curaBase) {
        int Bonus = (int) Math.round(curaBase * getBonusCuraPercentual() / 100.0);
        return curaBase + Bonus;
    }

    @Override
    protected void aprimorarAtributo() {
        inteligencia += INTELIGENCIA_POR_NIVEL;
    }

    public int getBonusCuraPercentual() {
        return inteligencia * PERCENTUAL_POR_PONTO;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    private void setInteligencia(int inteligencia) {
        if (inteligencia < 0) {
            throw new IllegalArgumentException("A inteligencia não pode ser negativa");
        }
        this.inteligencia = inteligencia;
    }
}
