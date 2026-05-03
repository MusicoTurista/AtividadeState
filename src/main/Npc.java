package main;

public class Npc {
    private NpcEstado estado;

    public Npc(){
        this.estado = NpcEstadoDesocupado.getInstance();
    }

    public void setEstado(NpcEstado estado){
        this.estado = estado;
    }

    public boolean desocupar(){
        return estado.desocupar(this);
    }

    public boolean procurar(){
        return estado.procurar(this);
    }

    public boolean atacar(){
        return estado.atacar(this);
    }

    public boolean fugir(){
        return estado.fugir(this);
    }

    public boolean morrer(){
        return estado.morrer(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }
    public NpcEstado getEstado() {
        return estado;
    }
}
