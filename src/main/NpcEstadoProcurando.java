package main;

public class NpcEstadoProcurando extends NpcEstado{
    private NpcEstadoProcurando(){};
    private static NpcEstadoProcurando instance = new NpcEstadoProcurando();
    public static NpcEstadoProcurando getInstance(){
        return instance;
    }

    public String getEstado(){
        return "Procurando";
    }

    public boolean desocupar(Npc npc){
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        return true;
    }

    public boolean atacar(Npc npc){
        npc.setEstado(NpcEstadoAtacando.getInstance());
        return true;
    }

    public boolean fugir(Npc npc){
        npc.setEstado(NpcEstadoFugindo.getInstance());
        return true;
    }

    public boolean morrer(Npc npc){
        npc.setEstado(NpcEstadoMorto.getInstance());
        return true;
    }
}
