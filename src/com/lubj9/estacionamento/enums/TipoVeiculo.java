package com.lubj9.estacionamento.enums;

public enum TipoVeiculo {
    MOTO(5.0),
    CARRO(8.0),
    CAMINHAO(15.0);
    private final double tarifaHora;
    TipoVeiculo(double tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }
}

