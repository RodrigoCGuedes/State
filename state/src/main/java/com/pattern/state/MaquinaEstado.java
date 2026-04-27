package com.pattern.state;

public abstract class MaquinaEstado {

    public abstract String getEstado();

    public boolean ligar(MaquinaDeLavar maquina) {
        return false;
    }

    public boolean iniciarLavagem(MaquinaDeLavar maquina) {
        return false;
    }

    public boolean centrifugar(MaquinaDeLavar maquina) {
        return false;
    }

    public boolean desligar(MaquinaDeLavar maquina) {
        return false;
    }
}