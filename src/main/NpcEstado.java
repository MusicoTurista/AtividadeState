package main;

public abstract class NpcEstado {
    public abstract String getEstado();

    public boolean desocupar(Npc npc){
        return false;
    }

    public boolean procurar(Npc npc){
        return false;
    }

    public boolean atacar(Npc npc){
        return false;
    }

    public boolean fugir(Npc npc){
        return false;
    }

    public boolean morrer(Npc npc){
        return false;
    }
}
