import java.util.Map;

public class Cartao {
    public String partida_id;
    public String rodata;
    public String clube;
    public String cartao; // Amarelo ou Vermelho
    public String atleta;
    public String num_camisa;
    public String posicao;
    public String minuto;

    // Construtor que recebe a linha do CSV (Map) e preenche os dados
    public Cartao(Map<String, String> mapa) {
        this.partida_id = mapa.get("partida_id");
        this.rodata = mapa.get("rodata");
        this.clube = mapa.get("clube");
        this.cartao = mapa.get("cartao");
        this.atleta = mapa.get("atleta");
        this.num_camisa = mapa.get("num_camisa");
        this.posicao = mapa.get("posicao");
        this.minuto = mapa.get("minuto");
    }
}
