import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        LocalDateTime inicioExecucao = LocalDateTime.now();

        Consumer<String> imprimir = mensagem -> System.out.println(mensagem);

        imprimir.accept("Lendo arquivos e calculando as informações...");
        imprimir.accept("Início da execução: " + inicioExecucao);
        imprimir.accept("");

        Supplier<List<Partida>> fornecedorListaPartidas = ArrayList::new;
        Supplier<List<Gol>> fornecedorListaGols = ArrayList::new;
        Supplier<List<Cartao>> fornecedorListaCartoes = ArrayList::new;
        Supplier<Map<String, Integer>> fornecedorMapaContagem = HashMap::new;

        List<Map<String, String>> mapasPartidas = LeitorCSV.lerCsv("campeonato-brasileiro-full.csv");
        List<Partida> partidas = fornecedorListaPartidas.get();

        Consumer<Map<String, String>> adicionarPartida = mapa -> partidas.add(new Partida(mapa));
        mapasPartidas.forEach(adicionarPartida);

        List<Map<String, String>> mapasGols = LeitorCSV.lerCsv("campeonato-brasileiro-gols.csv");
        List<Gol> gols = fornecedorListaGols.get();

        Consumer<Map<String, String>> adicionarGol = mapa -> gols.add(new Gol(mapa));
        mapasGols.forEach(adicionarGol);

        List<Map<String, String>> mapasCartoes = LeitorCSV.lerCsv("campeonato-brasileiro-cartoes.csv");
        List<Cartao> cartoes = fornecedorListaCartoes.get();

        Consumer<Map<String, String>> adicionarCartao = mapa -> cartoes.add(new Cartao(mapa));
        mapasCartoes.forEach(adicionarCartao);

        imprimir.accept("=========================================================");
        imprimir.accept("RESULTADOS FINAIS");
        imprimir.accept("=========================================================");
        imprimir.accept("");

        // 1 - Os times que mais venceram jogos no ano 2008
        Map<String, Integer> vitorias2008 = fornecedorMapaContagem.get();

        Predicate<Partida> partidaEm2008 = p -> {
            LocalDate data = converterParaLocalDate(p.data);
            return data != null && data.getYear() == 2008;
        };

        Predicate<Partida> possuiVencedor = p ->
                p.vencedor != null && !p.vencedor.isEmpty() && !p.vencedor.equals("-");

        partidas.stream()
                .filter(partidaEm2008)
                .filter(possuiVencedor)
                .forEach(p -> vitorias2008.merge(p.vencedor, 1, Integer::sum));

        imprimir.accept("1 - Os times que mais venceram jogos no ano 2008: " + obterMaior(vitorias2008));

        // 2 - Os Estados que tiveram menos jogos dentro do período 2003 e 2022
        LocalDate inicioPeriodo = LocalDate.of(2003, 1, 1);
        LocalDate fimPeriodo = LocalDate.of(2022, 12, 31);

        List<Partida> partidasEntre2003e2022 = new ArrayList<>(partidas);

        Predicate<Partida> foraDoPeriodo = p -> {
            LocalDate data = converterParaLocalDate(p.data);
            return data == null || data.isBefore(inicioPeriodo) || data.isAfter(fimPeriodo);
        };

        partidasEntre2003e2022.removeIf(foraDoPeriodo);

        Map<String, Integer> contagemEstados = fornecedorMapaContagem.get();

        partidasEntre2003e2022.forEach(p -> {
            if (p.mandanteEstado != null && !p.mandanteEstado.isEmpty() && !p.mandanteEstado.equals("-")) {
                contagemEstados.merge(p.mandanteEstado, 1, Integer::sum);
            }
        });

        List<String> estadosDistintosOrdenados = partidasEntre2003e2022.stream()
                .map(p -> p.mandanteEstado)
                .filter(estado -> estado != null && !estado.isEmpty() && !estado.equals("-"))
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        imprimir.accept("2 - Os Estados que tiveram menos jogos dentro do período 2003 e 2022: "
                + obterMenor(contagemEstados));

        // 3, 4 e 5 - Gols
        Map<String, Integer> golsGerais = fornecedorMapaContagem.get();
        Map<String, Integer> golsPenalti = fornecedorMapaContagem.get();
        Map<String, Integer> golsContra = fornecedorMapaContagem.get();

        gols.forEach(g -> {
            if (g.atleta != null && !g.atleta.isEmpty()) {
                String atletaLimpado = g.atleta.replace("\"", "").trim();
                String tipo = g.tipo_de_gol != null
                        ? g.tipo_de_gol.toLowerCase().replace("\"", "").trim()
                        : "";

                if (tipo.contains("contra")) {
                    golsContra.merge(atletaLimpado, 1, Integer::sum);
                } else {
                    golsGerais.merge(atletaLimpado, 1, Integer::sum);

                    if (tipo.contains("penalty") || tipo.contains("pênalti") || tipo.contains("penalti")) {
                        golsPenalti.merge(atletaLimpado, 1, Integer::sum);
                    }
                }
            }
        });

        imprimir.accept("3 - O jogador que mais fez gols: " + obterMaior(golsGerais));
        imprimir.accept("4 - O jogador que mais fez gols de pênaltis: " + obterMaior(golsPenalti));
        imprimir.accept("5 - O jogador que mais fez gols contras: " + obterMaior(golsContra));

        // 6 e 7 - Cartões
        Map<String, Integer> cartoesAmarelos = fornecedorMapaContagem.get();
        Map<String, Integer> cartoesVermelhos = fornecedorMapaContagem.get();

        cartoes.forEach(c -> {
            if (c.atleta != null && !c.atleta.isEmpty() && c.cartao != null) {
                String atletaLimpado = c.atleta.replace("\"", "").trim();
                String tipoCartao = c.cartao.toLowerCase().replace("\"", "").trim();

                if (tipoCartao.contains("amarelo")) {
                    cartoesAmarelos.merge(atletaLimpado, 1, Integer::sum);
                } else if (tipoCartao.contains("vermelho")) {
                    cartoesVermelhos.merge(atletaLimpado, 1, Integer::sum);
                }
            }
        });

        imprimir.accept("6 - O jogador que mais recebeu cartões amarelos: " + obterMaior(cartoesAmarelos));
        imprimir.accept("7 - O jogador que mais recebeu cartões vermelhos: " + obterMaior(cartoesVermelhos));

        // 8 - Placar da partida com mais gols
        Comparator<Partida> compararPorTotalDeGols = Comparator.comparingInt(
                p -> p.mandantePlacar + p.visitantePlacar
        );

        Partida partidaComMaisGols = partidas.stream()
                .max(compararPorTotalDeGols)
                .orElse(null);

        if (partidaComMaisGols != null) {
            int maiorNumeroDeGolsNoJogo =
                    partidaComMaisGols.mandantePlacar + partidaComMaisGols.visitantePlacar;

            imprimir.accept("8 - O placar da partida com mais gols: "
                    + partidaComMaisGols.mandante + " " + partidaComMaisGols.mandantePlacar + " x "
                    + partidaComMaisGols.visitantePlacar + " " + partidaComMaisGols.visitante
                    + " (Total de " + maiorNumeroDeGolsNoJogo + " gols na partida)");
        }

        imprimir.accept("");
        imprimir.accept("Estados distintos considerados entre 2003 e 2022: " + estadosDistintosOrdenados.size());
        imprimir.accept("---------------------------------------------------------");
    }

    private static String obterMaior(Map<String, Integer> mapa) {
        if (mapa.isEmpty()) {
            return "Nenhum dado encontrado";
        }

        int maxValor = mapa.values()
                .stream()
                .max(Integer::compareTo)
                .orElse(0);

        List<String> maioresChaves = new ArrayList<>();

        mapa.forEach((chave, valor) -> {
            if (valor == maxValor) {
                maioresChaves.add(chave);
            }
        });

        maioresChaves.sort(Comparator.naturalOrder());

        return String.join(", ", maioresChaves) + " (" + maxValor + ")";
    }

    private static String obterMenor(Map<String, Integer> mapa) {
        if (mapa.isEmpty()) {
            return "Nenhum dado encontrado";
        }

        int minValor = mapa.values()
                .stream()
                .min(Integer::compareTo)
                .orElse(0);

        List<String> menoresChaves = new ArrayList<>();

        mapa.forEach((chave, valor) -> {
            if (valor == minValor) {
                menoresChaves.add(chave);
            }
        });

        menoresChaves.sort(Comparator.naturalOrder());

        return String.join(", ", menoresChaves) + " (" + minValor + ")";
    }

    private static LocalDate converterParaLocalDate(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }

        try {
            String dataLimpa = data.replace("\"", "").trim();
            String dataSemHora = dataLimpa.split(" ")[0];

            if (dataSemHora.contains("/")) {
                DateTimeFormatter formatoBrasileiro = DateTimeFormatter.ofPattern("d/M/yyyy");
                return LocalDate.parse(dataSemHora, formatoBrasileiro);
            }

            if (dataSemHora.contains("-")) {
                return LocalDate.parse(dataSemHora);
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }
}


