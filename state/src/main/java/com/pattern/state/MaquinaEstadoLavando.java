package com.pattern.state;

public class MaquinaEstadoLavando extends MaquinaEstado {

    private MaquinaEstadoLavando() {}
    private static MaquinaEstadoLavando instance = new MaquinaEstadoLavando();

    public static MaquinaEstadoLavando getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Lavando";
    }

    @Override
    public boolean centrifugar(MaquinaDeLavar maquina) {
        maquina.setEstado(MaquinaEstadoCentrifugando.getInstance());
        return true;
    }

    @Override
    public boolean desligar(MaquinaDeLavar maquina) {
        maquina.setEstado(MaquinaEstadoDesligada.getInstance());
        return true;
    }
}