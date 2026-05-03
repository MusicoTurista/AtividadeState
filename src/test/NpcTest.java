package test;

import main.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NpcTest {
    Npc npc;

    @BeforeEach
    public void setUp() {
        npc = new Npc();
    }

    //Desocupado
    @Test
    public void NpcDesocupadoNaoDeveDesocupar() {
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        assertFalse(npc.desocupar());
    }
    @Test
    public void NpcDesocupadoDeveProcurar() {
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        assertTrue(npc.procurar());
        assertEquals(NpcEstadoProcurando.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcDesocupadoNaoDeveAtacar() {
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        assertFalse(npc.atacar());
    }
    @Test
    public void NpcDesocupadoDeveFugir() {
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        assertTrue(npc.fugir());
        assertEquals(NpcEstadoFugindo.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcDesocupadoDeveMorrer() {
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        assertTrue(npc.morrer());
        assertEquals(NpcEstadoMorto.getInstance(), npc.getEstado());
    }

    //Fugindo
    @Test
    public void NpcFugindoDeveDesocupar() {
        npc.setEstado(NpcEstadoFugindo.getInstance());
        assertTrue(npc.desocupar());
        assertEquals(NpcEstadoDesocupado.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcFugindoNaoDeveProcurar() {
        npc.setEstado(NpcEstadoFugindo.getInstance());
        assertFalse(npc.procurar());
    }
    @Test
    public void NpcFugindoNaoDeveAtacar() {
        npc.setEstado(NpcEstadoFugindo.getInstance());
        assertFalse(npc.atacar());
    }
    @Test
    public void NpcFugindoNaoDeveFugir() {
        npc.setEstado(NpcEstadoFugindo.getInstance());
        assertFalse(npc.fugir());
    }
    @Test
    public void NpcFugindoDeveMorrer() {
        npc.setEstado(NpcEstadoFugindo.getInstance());
        assertTrue(npc.morrer());
        assertEquals(NpcEstadoMorto.getInstance(), npc.getEstado());
    }

    //Procurando
    @Test
    public void NpcProcurandoDeveDesocupar() {
        npc.setEstado(NpcEstadoProcurando.getInstance());
        assertTrue(npc.desocupar());
        assertEquals(NpcEstadoDesocupado.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcProcurandoNaoDeveProcurar() {
        npc.setEstado(NpcEstadoProcurando.getInstance());
        assertFalse(npc.procurar());
    }
    @Test
    public void NpcProcurandoDeveAtacar() {
        npc.setEstado(NpcEstadoProcurando.getInstance());
        assertTrue(npc.atacar());
        assertEquals(NpcEstadoAtacando.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcProcurandoDeveFugir() {
        npc.setEstado(NpcEstadoProcurando.getInstance());
        assertTrue(npc.fugir());
        assertEquals(NpcEstadoFugindo.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcProcurandoDeveMorrer() {
        npc.setEstado(NpcEstadoProcurando.getInstance());
        assertTrue(npc.morrer());
        assertEquals(NpcEstadoMorto.getInstance(), npc.getEstado());
    }

    //Atacando
    @Test
    public void NpcAtacandoNaoDeveDesocupar() {
        npc.setEstado(NpcEstadoAtacando.getInstance());
        assertFalse(npc.desocupar());
    }
    @Test
    public void NpcAtacandoDeveProcurar() {
        npc.setEstado(NpcEstadoAtacando.getInstance());
        assertTrue(npc.procurar());
        assertEquals(NpcEstadoProcurando.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcAtacandoNaoDeveAtacar() {
        npc.setEstado(NpcEstadoAtacando.getInstance());
        assertFalse(npc.atacar());
    }
    @Test
    public void NpcAtacandoDeveFugir() {
        npc.setEstado(NpcEstadoAtacando.getInstance());
        assertTrue(npc.fugir());
        assertEquals(NpcEstadoFugindo.getInstance(), npc.getEstado());
    }
    @Test
    public void NpcAtacandoDeveMorrer() {
        npc.setEstado(NpcEstadoAtacando.getInstance());
        assertTrue(npc.morrer());
        assertEquals(NpcEstadoMorto.getInstance(), npc.getEstado());
    }

    //Morto
    @Test
    public void NpcMortoNaoDeveDesocupar() {
        npc.setEstado(NpcEstadoMorto.getInstance());
        assertFalse(npc.desocupar());
    }
    @Test
    public void NpcMortoNaoDeveProcurar() {
        npc.setEstado(NpcEstadoMorto.getInstance());
        assertFalse(npc.procurar());
    }
    @Test
    public void NpcMortoNaoDeveAtacar() {
        npc.setEstado(NpcEstadoMorto.getInstance());
        assertFalse(npc.atacar());
    }
    @Test
    public void NpcMortoNaoDeveFugir() {
        npc.setEstado(NpcEstadoMorto.getInstance());
        assertFalse(npc.fugir());
    }
    @Test
    public void NpcMortoNaoDeveMorrer() {
        npc.setEstado(NpcEstadoMorto.getInstance());
        assertFalse(npc.morrer());
    }
}
