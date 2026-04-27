package com.pattern.state;

public class MaquinaEstadoDesligada extends MaquinaEstado {

    private MaquinaEstadoDesligada() {}
    private static MaquinaEstadoDesligada instance = new MaquinaEstadoDesligada();

    public static MaquinaEstadoDesligada getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Desligada";
    }

    @Override
    public boolean ligar(MaquinaDeLavar maquina) {
        maquina.setEstado(MaquinaEstadoEnchendo.getInstance());
        return true;
    }
}