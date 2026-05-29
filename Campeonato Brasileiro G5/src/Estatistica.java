import java.util.Map;

public class Estatistica {
    private String partidaId;
    private String clube;
    private int chutes;
    private int chutesNoAlvo;
    private String posseDeBola;
    private int passes;
    private String precisaoPasses;
    private int faltas;
    private int cartoesAmarelos;
    private int cartoesVermelhos;
    private int impedimentos;
    private int escanteios;

    // Construtor privado
    private Estatistica() {}

    public static Estatistica fromMap(Map<String, String> mapa) {
        Estatistica e = new Estatistica();
        e.partidaId = mapa.get("partida_id");
        e.clube = mapa.get("clube");

        // Usando o metodo seguro para converter texto em número
        e.chutes = parseIntSafe(mapa.get("chutes"));
        e.chutesNoAlvo = parseIntSafe(mapa.get("chutes_no_alvo"));
        e.posseDeBola = mapa.get("posse_de_bola");
        e.passes = parseIntSafe(mapa.get("passes"));
        e.precisaoPasses = mapa.get("precisao_passes");
        e.faltas = parseIntSafe(mapa.get("faltas"));
        e.cartoesAmarelos = parseIntSafe(mapa.get("cartao_amarelo"));
        e.cartoesVermelhos = parseIntSafe(mapa.get("cartao_vermelho"));
        e.impedimentos = parseIntSafe(mapa.get("impedimentos"));
        e.escanteios = parseIntSafe(mapa.get("escanteios"));
        return e;
    }

    // Metodo auxiliar para evitar quebra de código (NumberFormatException)
    private static int parseIntSafe(String valor) {
        if (valor == null || valor.trim().isEmpty() || valor.equals("-")) {
            return 0;
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException ex) {
            return 0; // Retorna 0 caso a conversão falhe
        }
    }

    // Getters
    public String getPartidaId() { return partidaId; }
    public String getClube() { return clube; }
    public int getChutes() { return chutes; }
    public int getChutesNoAlvo() { return chutesNoAlvo; }
    public String getPosseDeBola() { return posseDeBola; }
    public int getPasses() { return passes; }
    public String getPrecisaoPasses() { return precisaoPasses; }
    public int getFaltas() { return faltas; }
    public int getCartoesAmarelos() { return cartoesAmarelos; }
    public int getCartoesVermelhos() { return cartoesVermelhos; }
    public int getImpedimentos() { return impedimentos; }
    public int getEscanteios() { return escanteios; }
}
