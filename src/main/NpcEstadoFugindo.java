package main;

public class NpcEstadoFugindo extends NpcEstado{
    private NpcEstadoFugindo() {};
    private static NpcEstadoFugindo instance = new NpcEstadoFugindo();
    public static NpcEstadoFugindo getInstance(){
        return instance;
    }

    public String getEstado(){
        return "Fugindo";
    }

    public boolean desocupar(Npc npc){
        npc.setEstado(NpcEstadoDesocupado.getInstance());
        return true;
    }

    public boolean morrer(Npc npc){
        npc.setEstado(NpcEstadoMorto.getInstance());
        return true;
    }
}
