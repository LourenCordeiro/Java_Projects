package br.com.JAVA_GAME1.model.personagem;

public class Explorador extends Personagem {

    public static final int RESISTENCIA_INICIAL = 6;
    private static final int RESISTENCIA_POR_NIVEL = 2;

    private int resistencia;

    public Explorador() {
        this(VIDA_INICIAL, NIVEL_INICIAL, 0, RESISTENCIA_INICIAL);
    }

    public Explorador(int vida, int nivel, int pontosXP, int resistencia) {
        super(vida, nivel, pontosXP);
        setResistencia(resistencia);
    }

    @Override
    public TipoPersonagem getTipo() {
        return TipoPersonagem.EXPLORADOR;
    }

    @Override
    public String getDescricaoAtributo() {
        return "Resistência: " + resistencia + " (-" + getReducaoDeDano() + "de dano por golpe)";
    }

    @Override
    protected int calcularDanoRecebido(int danoBase) {
        if (danoBase == 0) {
            return 0;
        }
        return Math.max(1, danoBase - getReducaoDeDano());
    }

    @Override
    protected void aprimorarAtributo() {
        resistencia += RESISTENCIA_POR_NIVEL;
    }

    public int getReducaoDeDano() {
        return resistencia / 3;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        if (resistencia < 0) {
            throw new IllegalArgumentException("A resistência não pode ser negativa");
        }
        this.resistencia = resistencia;
    }
}
