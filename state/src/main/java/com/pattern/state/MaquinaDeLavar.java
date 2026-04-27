package com.pattern.state;

public class MaquinaDeLavar {

    private String modelo;
    private MaquinaEstado estado;

    public MaquinaDeLavar() {
        this.estado = MaquinaEstadoDesligada.getInstance();
    }

    public void setEstado(MaquinaEstado estado) {
        this.estado = estado;
    }

    public boolean ligar() {
        return estado.ligar(this);
    }

    public boolean iniciarLavagem() {
        return estado.iniciarLavagem(this);
    }

    public boolean centrifugar() {
        return estado.centrifugar(this);
    }

    public boolean desligar() {
        return estado.desligar(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public MaquinaEstado getEstado() {
        return estado;
    }
}