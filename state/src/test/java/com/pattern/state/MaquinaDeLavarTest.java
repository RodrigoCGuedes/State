package com.pattern.state;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MaquinaDeLavarTest {

    private MaquinaDeLavar maquina;

    @BeforeEach
    void setUp() {
        maquina = new MaquinaDeLavar();
    }

    @Test
    void deveLigarMaquina() {
        assertTrue(maquina.ligar());
        assertEquals("Enchendo", maquina.getNomeEstado());
    }

    @Test
    void naoDeveIniciarLavagemSeDesligada() {
        assertFalse(maquina.iniciarLavagem());
        assertEquals("Desligada", maquina.getNomeEstado());
    }

    @Test
    void deveIniciarLavagemSeEnchendo() {
        maquina.ligar();
        assertTrue(maquina.iniciarLavagem());
        assertEquals("Lavando", maquina.getNomeEstado());
    }

    @Test
    void deveCentrifugarSeLavando() {
        maquina.ligar();
        maquina.iniciarLavagem();
        assertTrue(maquina.centrifugar());
        assertEquals("Centrifugando", maquina.getNomeEstado());
    }

    @Test
    void deveDesligarSeCentrifugando() {
        maquina.ligar();
        maquina.iniciarLavagem();
        maquina.centrifugar();
        assertTrue(maquina.desligar());
        assertEquals("Desligada", maquina.getNomeEstado());
    }

    @Test
    void deveDesligarSeEnchendo() {
        maquina.ligar();
        assertTrue(maquina.desligar());
        assertEquals("Desligada", maquina.getNomeEstado());
    }
}