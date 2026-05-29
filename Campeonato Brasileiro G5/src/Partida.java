import java.util.Map;

public class Partida {
    public String data;
    public String mandante;
    public String visitante;
    public String vencedor;
    public String mandanteEstado;
    public int mandantePlacar;
    public int visitantePlacar;

    public Partida(Map<String, String> mapa) {
        // Usa o metodo limpar para arrancar as aspas duplas de tudo!
        this.data = limpar(mapa.get("data"));
        this.mandante = limpar(mapa.get("mandante"));
        this.visitante = limpar(mapa.get("visitante"));
        this.vencedor = limpar(mapa.get("vencedor"));

        // Pega o Estado com o E maiúsculo (como está no seu CSV)
        this.mandanteEstado = limpar(mapa.get("mandante_Estado"));

        // Pega o Placar com o P maiúsculo
        String pM = limpar(mapa.get("mandante_Placar"));
        try {
            this.mandantePlacar = pM.isEmpty() ? 0 : Integer.parseInt(pM);
        } catch (Exception e) { this.mandantePlacar = 0; }

        String pV = limpar(mapa.get("visitante_Placar"));
        try {
            this.visitantePlacar = pV.isEmpty() ? 0 : Integer.parseInt(pV);
        } catch (Exception e) { this.visitantePlacar = 0; }
    }

    // Metodo auxiliar que remove as aspas e espaços invisíveis
    private String limpar(String valor) {
        if (valor == null) return "";
        return valor.replace("\"", "").trim();
    }
}

