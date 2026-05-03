package main;

public class NpcEstadoMorto extends NpcEstado{
    private NpcEstadoMorto() {};
    private static NpcEstadoMorto instance = new NpcEstadoMorto();
    public static NpcEstadoMorto getInstance(){
        return instance;
    }

    public String getEstado(){
        return "Morto";
    }
}
