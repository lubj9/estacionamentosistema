package com.lubj9.estacionamento.model;

import com.lubj9.estacionamento.enums.StatusVaga;
import com.lubj9.estacionamento.enums.TipoVeiculo;

public class Vaga {
    private int numero;
    private int andar;
    private final TipoVeiculo tipoCompativel;
    private final StatusVaga status;

    public Vaga(int numero, TipoVeiculo tipoCompativel, int andar) {
        if (tipoCompativel == null) {
            throw new IllegalArgumentException("Tipo compativel nao pode ser nulo");
        }
        this.numero = numero;
        this.tipoCompativel = tipoCompativel;
        this.andar = andar;
        this.status = StatusVaga.LIVRE;
    }
    public StatusVaga getStatus() {
        return status;
    }

    public TipoVeiculo getTipoCompativel() {
        return tipoCompativel;
    }

    public int getAndar() {
        return andar;
    }

    public int getNumero() {
        return numero;
    }

    public tipoCompativel(Veiculo tipo) {
        tipo =
    }

}
