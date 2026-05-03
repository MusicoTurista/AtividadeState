package main;

public class NpcEstadoAtacando extends NpcEstado{
    private NpcEstadoAtacando() {};
    private static NpcEstadoAtacando instance = new NpcEstadoAtacando();
    public static NpcEstadoAtacando getInstance(){
        return instance;
    }

    public String getEstado(){
        return "Atacando";
    }

    public boolean procurar(Npc npc){
        npc.setEstado(NpcEstadoProcurando.getInstance());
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
