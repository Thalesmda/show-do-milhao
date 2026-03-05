package com.thales.showdomilhao.dto;

/**
 * @author Thales Monteiro
 * @since 2026
 */
public class RespostaDTO {

    private boolean correta;
    private boolean ativo;
    private double valorAcumulado;

    public RespostaDTO(boolean correta, boolean ativo, double valorAcumulado) {
        this.correta = correta;
        this.ativo = ativo;
        this.valorAcumulado = valorAcumulado;
    }

    public boolean isCorreta() {
        return correta;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public double getValorAcumulado() {
        return valorAcumulado;
    }

}