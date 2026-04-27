package com.pattern.state;

public class MaquinaEstadoCentrifugando extends MaquinaEstado {

    private MaquinaEstadoCentrifugando() {}
    private static MaquinaEstadoCentrifugando instance = new MaquinaEstadoCentrifugando();

    public static MaquinaEstadoCentrifugando getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Centrifugando";
    }

    @Override
    public boolean desligar(MaquinaDeLavar maquina) {
        maquina.setEstado(MaquinaEstadoDesligada.getInstance());
        return true;
    }
}