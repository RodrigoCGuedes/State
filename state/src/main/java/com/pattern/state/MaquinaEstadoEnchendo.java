package com.pattern.state;

public class MaquinaEstadoEnchendo extends MaquinaEstado {

    private MaquinaEstadoEnchendo() {}
    private static MaquinaEstadoEnchendo instance = new MaquinaEstadoEnchendo();

    public static MaquinaEstadoEnchendo getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Enchendo";
    }

    @Override
    public boolean iniciarLavagem(MaquinaDeLavar maquina) {
        maquina.setEstado(MaquinaEstadoLavando.getInstance());
        return true;
    }

    @Override
    public boolean desligar(MaquinaDeLavar maquina) {
        maquina.setEstado(MaquinaEstadoDesligada.getInstance());
        return true;
    }
}