package com.lubj9.estacionamento.model;

import com.lubj9.estacionamento.enums.TipoVeiculo;

public class Veiculo {
    private String placa;
    private String modelo;
    private final TipoVeiculo tipo;

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public String getModelo() {
        return modelo;
    }

    private static final String pMercoSul = "^([A-Z]{3}-?[0-9]{4}|[A-Z]{3}[0-9][A-Z][0-9]{2})$";

    public Veiculo(String placa, String modelo, String tipo) {
        if (placa == null || !placa.matches(pMercoSul)) {
            throw new IllegalArgumentException("Placa nula ou em formato invalido");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("tipo do veiculo nao pode ser nulo");
        }
        this.placa = placa;
        this.modelo = modelo;
        this.tipo = tipo;
    }
}