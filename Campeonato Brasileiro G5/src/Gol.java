import java.util.Map;

public class Gol {
    public String partida_id;
    public String rodata;
    public String clube;
    public String atleta;
    public String minuto;
    public String tipo_de_gol;

    // Construtor que recebe a linha do CSV (Map) e preenche os dados
    public Gol(Map<String, String> mapa) {
        this.partida_id = mapa.get("partida_id");
        this.rodata = mapa.get("rodata");
        this.clube = mapa.get("clube");
        this.atleta = mapa.get("atleta");
        this.minuto = mapa.get("minuto");
        this.tipo_de_gol = mapa.get("tipo_de_gol");
    }
}


