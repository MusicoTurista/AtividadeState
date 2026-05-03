package main;

public class NpcEstadoDesocupado extends NpcEstado{

    private NpcEstadoDesocupado() {};
    private static NpcEstadoDesocupado instance = new NpcEstadoDesocupado();
    public static NpcEstadoDesocupado getInstance(){
        return instance;
    }

    public String getEstado(){
        return "Desocupado";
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
