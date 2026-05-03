package main;

public class Npc {
    private NpcEstado estado;

    public Npc(){
        this.estado = NpcEstadoDesocupado.getInstance();
    }

    public void setEstado(NpcEstado estado){
        this.estado = estado;
    }

    public boolean desocupar(Npc npc){
        return estado.desocupar(this);
    }

    public boolean procurar(Npc npc){
        return estado.procurar(this);
    }

    public boolean atacar(Npc npc){
        return estado.atacar(this);
    }

    public boolean fugir(Npc npc){
        return estado.fugir(this);
    }

    public boolean morrer(Npc npc){
        return estado.morrer(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

}
